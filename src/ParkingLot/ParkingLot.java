package ParkingLot;

import ParkingLot.entity.Floor;
import ParkingLot.entity.ParkingSlot;
import ParkingLot.entity.Ticket;
import ParkingLot.entity.Vehicle;
import ParkingLot.service.ParkingSlotService;
import ParkingLot.service.TicketService;
import ParkingLot.util.VehicleType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static ParkingLot.util.DistanceCalculationStrategy.SLOT_NUM;
import static ParkingLot.util.VehicleType.CAR;

public class ParkingLot {

    static ParkingSlotService parkingSlotService = new ParkingSlotService();
    static TicketService ticketService = new TicketService();
    static List<Floor> floors;

    public static void main(String[] args) {
        floors = new ArrayList<>();
        for(int i=0; i<2; i++) {
            floors.add(new Floor(i, 2, 2));
        }
        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for(int i=0; i<5; i++) {
            int finalI = i;
            executorService.submit(() -> park(new Vehicle("1"+ finalI, CAR)));
        }
    }

    private static void park(Vehicle vehicle) {
        String vehicleId = vehicle.getVehicleId();
        VehicleType vehicleType = vehicle.getVehicleType();
        Floor floor = null;
        System.out.println("Called park for vehicle: " + vehicleId);
        ParkingSlot slot = null;
        for(Floor f : floors) {
            slot = parkingSlotService.getNearestParkingSlot(SLOT_NUM, f, vehicleType);
            if(slot != null) {
                System.out.println("Slot found: " + slot.getSlotId() + " on floor: " + f.getFloorNum());
                floor = f;
                break;
            }
        }

        if(slot == null) {
            System.out.println("No parking slot found");
            return;
        }

        Ticket ticket = ticketService.createTicket(floor.getFloorNum(), vehicleId, slot.getSlotId());
        System.out.println("Vehicle is parked, ticket id: " + ticket);
    }

    private static void unpark(Vehicle vehicle) {
        // TODO: just update ticket, calculate price, add back slot
    }
}
