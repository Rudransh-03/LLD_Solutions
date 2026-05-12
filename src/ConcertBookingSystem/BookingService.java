package ConcertBookingSystem;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;

import static ConcertBookingSystem.BookingStatus.*;
import static ConcertBookingSystem.SeatStatus.*;

public class BookingService {

    private final Map<String, BlockingQueue<BookingRequest>> concertIdVsWaitQueue = new ConcurrentHashMap<>();
    private final Map<String, Concert> concertIdVsConcert;
    private final Map<String, Customer> customerIdVsCustomer;
    private final Map<String, Seat> seatIdVsSeat;
    private final Map<String, Booking> bookingIdVsBooking;
    private final PaymentService paymentService;
    private final ScheduledExecutorService timeoutExecutor =
            Executors.newScheduledThreadPool(2);

    ExecutorService executorService = Executors.newFixedThreadPool(3);

    public BookingService(Map<String, Customer> customerIdVsCustomer, Map<String, Concert> concertIdVsConcert, Map<String, Seat> seatIdVsSeat, PaymentService paymentService, Map<String, Booking> bookingIdVsBooking) {
        this.customerIdVsCustomer = customerIdVsCustomer;
        this.concertIdVsConcert = concertIdVsConcert;
        this.seatIdVsSeat = seatIdVsSeat;
        this.paymentService = paymentService;
        this.bookingIdVsBooking = bookingIdVsBooking;
    }

    public void addTicketBookingRequest(String concertId, SeatCategory category, String customerId, String seatId) {
        System.out.println("Starting to book tickets");
        Customer customer = customerIdVsCustomer.get(customerId);
        BlockingQueue<BookingRequest> requests = concertIdVsWaitQueue.computeIfAbsent(concertId, k -> new LinkedBlockingQueue<>());
        requests.add(new BookingRequest(customer, category, seatId));
    }

    public void bookTicket() {
        for (int i = 0; i < 3; i++) {
            executorService.submit(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    for (String concertId : concertIdVsWaitQueue.keySet()) {
                        BookingRequest request =
                                concertIdVsWaitQueue.get(concertId).poll();
                        if (request == null) {
                            continue;
                        }
                        SeatCategory category = request.getCategory();
                        String seatId = request.getSeatId();
                        Seat seat = seatIdVsSeat.get(seatId);
                        String key = concertId + "__" + category;
                        if (!concertIdVsConcert.get(concertId)
                                .getConcertIdVsSeatCategoryVsSeats()
                                .get(key)
                                .contains(seat)) {
                            System.out.println("INVALID SEAT");
                            continue;
                        }
                        if (!seat.getStatus().equals(AVAILABLE)) {
                            continue;
                        }
                        Booking booking;
                        synchronized (seat) {
                            if (!seat.getStatus().equals(AVAILABLE)) {
                                continue;
                            }
                            seat.setStatus(LOCKED);

                            // follwing can happen outisde synchronized too
                            booking = new Booking(
                                    UUID.randomUUID().toString(),
                                    request.getCustomer().getUserId(),
                                    concertId,
                                    seatId,
                                    category,
                                    100L,
                                    System.currentTimeMillis(),
                                    PENDING
                            );
                            bookingIdVsBooking.put(booking.getBookingId(), booking);
                        }

                        // expiry task
                        timeoutExecutor.schedule(() -> {
                            synchronized (seat) {
                                Booking latestBooking = bookingIdVsBooking.get(booking.getBookingId());
                                if (seat.getStatus().equals(LOCKED) && latestBooking.getBookingStatus().equals(PENDING)) {
                                    latestBooking.setBookingStatus(FAILED);
                                    seat.setStatus(AVAILABLE);
                                    System.out.println("Booking expired: " + latestBooking.getBookingId());
                                }
                            }
                        }, 60, TimeUnit.SECONDS);

                        try {
                            PaymentStatus paymentStatus = paymentService.makePayment(100L);
                            synchronized (seat) {
                                // timeout already happened
                                if (booking.getBookingStatus().equals(FAILED)) {
                                    paymentService.makeRefund(100L);
                                    continue;
                                }
                                if (paymentStatus.equals(PaymentStatus.SUCCESS)) {
                                    booking.setBookingStatus(COMPLETED);
                                    seat.setStatus(BOOKED);
                                    System.out.println("Booking completed: " + booking.getBookingId());
                                } else {
                                    booking.setBookingStatus(FAILED);
                                    seat.setStatus(AVAILABLE);
                                    System.out.println("Booking failed: " + booking.getBookingId());
                                }
                            }
                        } catch (Exception e) {
                            synchronized (seat) {
                                booking.setBookingStatus(FAILED);
                                seat.setStatus(AVAILABLE);
                            }
                        }
                    }

                }
            });
        }
    }
}
