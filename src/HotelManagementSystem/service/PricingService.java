package HotelManagementSystem.service;

import HotelManagementSystem.util.RoomCategory;

import static HotelManagementSystem.util.RoomCategory.REGULAR;

public class PricingService {

    public long getBookingCost(RoomCategory category, int numDays) {
        if (category.equals(REGULAR)) return 1000L * numDays;
        else return 3000L * numDays;
    }
}
