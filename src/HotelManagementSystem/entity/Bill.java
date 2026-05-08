package HotelManagementSystem.entity;

public class Bill {

    private String billId;
    private Booking booking;

    public Bill(String billId, Booking booking) {
        this.billId = billId;
        this.booking = booking;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}
