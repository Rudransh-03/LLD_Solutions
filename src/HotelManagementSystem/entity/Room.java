package HotelManagementSystem.entity;

import HotelManagementSystem.util.RoomCategory;
import HotelManagementSystem.util.RoomStatus;

public class Room implements Comparable<Room> {

    private String roomId;
    private RoomCategory category;
    private RoomStatus status;

    public Room(String roomId, RoomCategory category, RoomStatus status) {
        this.roomId = roomId;
        this.category = category;
        this.status = status;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public RoomCategory getCategory() {
        return category;
    }

    public void setCategory(RoomCategory category) {
        this.category = category;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }

    @Override
    public int compareTo(Room o) {
        return this.roomId.compareTo(o.roomId);
    }
}
