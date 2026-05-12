package ConcertBookingSystem;

public class BookingRequest {

    private Customer customer;
    private SeatCategory category;
    private String seatId;

    public BookingRequest(Customer customer, SeatCategory category, String seatId) {
        this.customer = customer;
        this.category = category;
        this.seatId = seatId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public SeatCategory getCategory() {
        return category;
    }

    public void setCategory(SeatCategory category) {
        this.category = category;
    }

    public String getSeatId() {
        return seatId;
    }

    public void setSeatId(String seatId) {
        this.seatId = seatId;
    }
}
