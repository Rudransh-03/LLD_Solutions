package ParkingLot.service;

import ParkingLot.entity.Ticket;

public class TicketService {

    public TicketService() {
    }

    public Ticket createTicket(int floorNum, String vehicleId, int parkingSlotId) {
        return new Ticket(floorNum, "Ticket:"+parkingSlotId, vehicleId, parkingSlotId);
    }
}
