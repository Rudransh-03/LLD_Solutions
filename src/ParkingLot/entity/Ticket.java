package ParkingLot.entity;

public class Ticket {

    private String ticketId;
    private String vehicleId;
    private int parkingSlotId;
    private int floorNum;
    private long startTimeMillis;
    private long endTimeMillis;
    private long price;

    public Ticket(int floorNum, String ticketId, String vehicleId, int parkingSlotId) {
        this.floorNum = floorNum;
        this.ticketId = ticketId;
        this.vehicleId = vehicleId;
        this.parkingSlotId = parkingSlotId;
        this.startTimeMillis = System.currentTimeMillis();
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public int getParkingSlotId() {
        return parkingSlotId;
    }

    public void setParkingSlotId(int parkingSlotId) {
        this.parkingSlotId = parkingSlotId;
    }

    public long getStartTimeMillis() {
        return startTimeMillis;
    }

    public void setStartTimeMillis(long startTimeMillis) {
        this.startTimeMillis = startTimeMillis;
    }

    public long getEndTimeMillis() {
        return endTimeMillis;
    }

    public void setEndTimeMillis(long endTimeMillis) {
        this.endTimeMillis = endTimeMillis;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public int getFloorNum() {
        return floorNum;
    }

    public void setFloorNum(int floorNum) {
        this.floorNum = floorNum;
    }
}
