package ConcertBookingSystem;

public class Booking {

    private String bookingId;
    private String userId;
    private String concertId;
    private String seatId;
    private SeatCategory category;
    private long totalAmount;
    private long bookingDateMillis;
    private BookingStatus bookingStatus;

    public Booking(String bookingId, String userId, String concertId, String seatId, SeatCategory category, long totalAmount, long bookingDateMillis, BookingStatus bookingStatus) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.concertId = concertId;
        this.seatId = seatId;
        this.category = category;
        this.totalAmount = totalAmount;
        this.bookingDateMillis = bookingDateMillis;
        this.bookingStatus = bookingStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getConcertId() {
        return concertId;
    }

    public void setConcertId(String concertId) {
        this.concertId = concertId;
    }

    public String getSeatId() {
        return seatId;
    }

    public void setSeatId(String seatId) {
        this.seatId = seatId;
    }

    public SeatCategory getCategory() {
        return category;
    }

    public void setCategory(SeatCategory category) {
        this.category = category;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public long getBookingDateMillis() {
        return bookingDateMillis;
    }

    public void setBookingDateMillis(long bookingDateMillis) {
        this.bookingDateMillis = bookingDateMillis;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
