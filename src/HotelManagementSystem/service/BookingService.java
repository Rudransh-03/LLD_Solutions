package HotelManagementSystem.service;

import HotelManagementSystem.entity.Bill;
import HotelManagementSystem.entity.Booking;
import HotelManagementSystem.entity.Room;
import HotelManagementSystem.util.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;

import static HotelManagementSystem.util.BookingStatus.*;
import static HotelManagementSystem.util.PaymentStatus.PENDING;
import static HotelManagementSystem.util.PaymentStatus.SUCCESS;
import static HotelManagementSystem.util.RoomStatus.AVAILABLE;

public class BookingService {

    private static final Map<String, Set<Booking>> userIdVsBookings = new ConcurrentHashMap<>();
    private static final Map<String, Booking> bookingIdVsBooking = new ConcurrentHashMap<>();
    private final Map<RoomCategory, PriorityBlockingQueue<Room>> roomCategoryVsAvailableRooms;
    private final Map<String, Room> roomIdVsRoom;
    private final BillingService billingService;
    private final PricingService pricingService;

    public BookingService(Map<RoomCategory, PriorityBlockingQueue<Room>> roomCategoryVsAvailableRooms,
                          Map<String, Room> roomIdVsRoom) {
        this.roomCategoryVsAvailableRooms = roomCategoryVsAvailableRooms;
        this.roomIdVsRoom = roomIdVsRoom;
        billingService = new BillingService();
        pricingService = new PricingService();
    }

    public void createBooking(String userId, RoomCategory category, int numDays, PaymentStrategy paymentStrategy) {
        if (roomCategoryVsAvailableRooms.get(category) == null) {
            System.out.println("No rooms available for the category: " + category.name());
        } else {
            PriorityBlockingQueue<Room> rooms = roomCategoryVsAvailableRooms.get(category);
            if (rooms.isEmpty()) {
                System.out.println("No rooms available for the category: " + category.name());
            }
            Bill generatedBill = null;
            Booking booking = null;
            PaymentStatus paymentStatus = PENDING;
            PaymentService paymentService = PaymentFactory.getPaymentService(paymentStrategy);
            long totalPrice = 0;
            Room room = null;
            try {
                room = rooms.poll();
                if (room == null) {
                    System.out.println("Rooms filled mid-way for the category: " + category.name());
                    return;
                }
                totalPrice = pricingService.getBookingCost(category, numDays);
                booking = new Booking(UUID.randomUUID().toString(), room.getRoomId(), userId, 5, totalPrice, BOOKED, paymentStrategy, 23423423434L,2342423889900L);
                addBookingToCollection(userId, booking);
                generatedBill = billingService.generateBill(booking);
                paymentStatus = paymentService.makePayment(totalPrice);
                room.setStatus(RoomStatus.BOOKED);
                System.out.println("Booking generated for room: " + room.getRoomId() + " and user: " + userId);
            } catch (Exception e) {
                System.out.println("Got error while trying to create the booking, rolling back everything: " + e.getMessage());
                rollbackBooking(userId, booking, generatedBill, paymentStatus, paymentService, totalPrice, rooms, room);
            }
        }
    }

    public void checkIn(String bookingId) {
        Booking booking = bookingIdVsBooking.get(bookingId);
        BookingStatus bookingStatus = booking.getStatus();
        long currentTimeInMillis = System.currentTimeMillis();
        if(!bookingStatus.equals(BOOKED) || (currentTimeInMillis < booking.getBookingStartDateMillis() || currentTimeInMillis > booking.getBookingEndDateMillis())) {
            System.out.println("Invalid request, check-in failed");
            return;
        }
        booking.setStatus(CHECKED_IN);
        booking.setCheckInDateMillis(currentTimeInMillis);
    }

    public void checkout(String bookingId) {
        Booking booking = bookingIdVsBooking.get(bookingId);
        BookingStatus bookingStatus = booking.getStatus();
        long currentTimeInMillis = System.currentTimeMillis();
        if(!bookingStatus.equals(CHECKED_IN)) {
            System.out.println("Invalid request, check-out failed");
            return;
        }
        booking.setStatus(CHECKED_OUT);
        booking.setCheckoutDateMillis(currentTimeInMillis);
        Room room = roomIdVsRoom.get(booking.getRoomId());
        PriorityBlockingQueue<Room> rooms = roomCategoryVsAvailableRooms.get(room.getCategory());
        rooms.add(room);
    }

    public void cancelBooking(String bookingId) {
        Booking booking = bookingIdVsBooking.get(bookingId);
        booking.setStatus(CANCELLED);
        PaymentService paymentService = PaymentFactory.getPaymentService(booking.getPaymentStrategy());
        Room room = roomIdVsRoom.get(booking.getRoomId());
        PriorityBlockingQueue<Room> rooms = roomCategoryVsAvailableRooms.get(room.getCategory());
        rooms.add(room);
        paymentService.refundPayment(100L, booking.getUserId());
    }

    private void addBookingToCollection(String userId, Booking booking) {
        userIdVsBookings.computeIfAbsent(userId, k -> ConcurrentHashMap.newKeySet()).add(booking);
        bookingIdVsBooking.put(booking.getBookingId(), booking);
    }

    private void rollbackBooking(String userId, Booking booking, Bill generatedBill, PaymentStatus paymentStatus, PaymentService paymentService, long totalPrice, PriorityBlockingQueue<Room> rooms, Room room) {
        if (booking != null) {
            booking.setStatus(FAILED);
            Set<Booking> userBookings = userIdVsBookings.get(userId);
            userBookings.remove(booking);
            userIdVsBookings.put(userId, userBookings);
            bookingIdVsBooking.put(booking.getBookingId(), booking);
        }
        if (generatedBill != null) {
            billingService.removeBill(generatedBill.getBillId());
        }
        if (paymentStatus.equals(SUCCESS)) {
            paymentService.refundPayment(totalPrice, userId);
        }
        room.setStatus(AVAILABLE);
        rooms.add(room);
    }
}
