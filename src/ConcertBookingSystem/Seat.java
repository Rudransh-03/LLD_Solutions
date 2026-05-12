package ConcertBookingSystem;

public class Seat {

    private String seatId;
    private SeatCategory category;
    private SeatStatus status;

    public Seat(String seatId, SeatCategory category, SeatStatus status) {
        this.seatId = seatId;
        this.category = category;
        this.status = status;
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

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }
}
