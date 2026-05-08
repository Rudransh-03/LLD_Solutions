package HotelManagementSystem;

import HotelManagementSystem.entity.Room;
import HotelManagementSystem.entity.User;
import HotelManagementSystem.service.BookingService;
import HotelManagementSystem.util.RoomCategory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;

import static HotelManagementSystem.util.PaymentStrategy.UPI;
import static HotelManagementSystem.util.RoomCategory.PREMIUM;
import static HotelManagementSystem.util.RoomCategory.REGULAR;
import static HotelManagementSystem.util.RoomStatus.AVAILABLE;

public class HotelManagementSystem {

    public static final Map<String, Room> roomIdVsRoom = new HashMap<>();
    public static final Map<RoomCategory, PriorityBlockingQueue<Room>> roomCategoryVsAvailableRooms = new HashMap<>();
    private static final List<User> users = new ArrayList<>();
    private static final BookingService bookingService = new BookingService(roomCategoryVsAvailableRooms, roomIdVsRoom);

    public static void main(String[] args) {
        addHotelRooms();
        createUsers();

        System.out.println("Hotel rooms added and users created");

        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 5; i++) {
            int finalI = i;
            executorService.submit(() -> {
                bookingService.createBooking("user" + finalI, REGULAR, 3, UPI);
            });
        }
    }

    private static void addHotelRooms() {
        PriorityBlockingQueue<Room> regularRooms = new PriorityBlockingQueue<>();
        PriorityBlockingQueue<Room> premiumRooms = new PriorityBlockingQueue<>();
        for (int i = 0; i < 3; i++) {
            Room room = new Room("R" + i, REGULAR, AVAILABLE);
            regularRooms.add(room);
            roomIdVsRoom.put(room.getRoomId(), room);
        }
        for (int i = 0; i < 5; i++) {
            Room room = new Room("P" + i, PREMIUM, AVAILABLE);
            premiumRooms.add(room);
            roomIdVsRoom.put(room.getRoomId(), room);
        }
        roomCategoryVsAvailableRooms.put(REGULAR, regularRooms);
        roomCategoryVsAvailableRooms.put(PREMIUM, premiumRooms);
    }

    private static void createUsers() {
        for (int i = 0; i < 8; i++) {
            User user = new User("user" + i, "user" + i + "@gmail.com");
            users.add(user);
        }
    }
}
