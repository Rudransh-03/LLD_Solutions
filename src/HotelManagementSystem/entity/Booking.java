package HotelManagementSystem.entity;

import HotelManagementSystem.util.BookingStatus;
import HotelManagementSystem.util.PaymentStrategy;

public class Booking {

    private String bookingId;
    private String roomId;
    private String userId;
    private int numDays;
    private long checkInDateMillis;
    private long checkoutDateMillis;
    private long totalPrice;
    private BookingStatus status;
    private PaymentStrategy paymentStrategy;
    private long bookingStartDateMillis;
    private long bookingEndDateMillis;

    public Booking(String bookingId, String roomId, String userId, int numDays, long totalPrice, BookingStatus status, PaymentStrategy paymentStrategy, long bookingStartDateMillis, long bookingEndDateMillis) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.userId = userId;
        this.numDays = numDays;
        this.totalPrice = totalPrice;
        this.status = status;
        this.paymentStrategy = paymentStrategy;
        this.bookingStartDateMillis = bookingStartDateMillis;
        this.bookingEndDateMillis = bookingEndDateMillis;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getNumDays() {
        return numDays;
    }

    public void setNumDays(int numDays) {
        this.numDays = numDays;
    }

    public long getCheckInDateMillis() {
        return checkInDateMillis;
    }

    public void setCheckInDateMillis(long checkInDateMillis) {
        this.checkInDateMillis = checkInDateMillis;
    }

    public long getCheckoutDateMillis() {
        return checkoutDateMillis;
    }

    public void setCheckoutDateMillis(long checkoutDateMillis) {
        this.checkoutDateMillis = checkoutDateMillis;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public long getBookingStartDateMillis() {
        return bookingStartDateMillis;
    }

    public void setBookingStartDateMillis(long bookingStartDateMillis) {
        this.bookingStartDateMillis = bookingStartDateMillis;
    }

    public long getBookingEndDateMillis() {
        return bookingEndDateMillis;
    }

    public void setBookingEndDateMillis(long bookingEndDateMillis) {
        this.bookingEndDateMillis = bookingEndDateMillis;
    }
}
