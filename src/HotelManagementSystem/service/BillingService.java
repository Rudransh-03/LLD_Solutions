package HotelManagementSystem.service;


import HotelManagementSystem.entity.Bill;
import HotelManagementSystem.entity.Booking;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BillingService {

    private static final Map<String, Booking> billIdVsBooking = new ConcurrentHashMap<>();

    public Bill generateBill(Booking booking) {
        System.out.println("Generated bill for bookingId: " + booking.getBookingId());
        Bill bill = new Bill(UUID.randomUUID().toString(), booking);
        billIdVsBooking.put(bill.getBillId(), booking);
        return bill;
    }

    public void removeBill(String billId) {
        billIdVsBooking.remove(billId);
    }
}
