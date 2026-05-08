package ParkingLot.service;

import ParkingLot.util.DistanceCalculationStrategy;
import ParkingLot.util.VehicleType;
import ParkingLot.entity.Floor;
import ParkingLot.entity.ParkingSlot;

import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

import static ParkingLot.util.DistanceCalculationStrategy.SLOT_NUM;

public class ParkingSlotService {

    public ParkingSlotService() {
    }

    public ParkingSlot getNearestParkingSlot(DistanceCalculationStrategy strategy, Floor floor, VehicleType vehicleType) {
        if (strategy.equals(SLOT_NUM)) {
            PriorityBlockingQueue<ParkingSlot> slots = floor.getVehicleTypeVsParkingSlots().get(vehicleType);
            return slots.poll(); // null if empty, thread-safe, done
        }
        return null;
    }

    public static void addSlotBack(Floor floor, ParkingSlot slot, VehicleType type) {
        Map<VehicleType, PriorityBlockingQueue<ParkingSlot>> vehicleTypeVsParkingSlots = floor.getVehicleTypeVsParkingSlots();
        PriorityBlockingQueue<ParkingSlot> parkingSlots = vehicleTypeVsParkingSlots.get(type);
        parkingSlots.add(slot);
        vehicleTypeVsParkingSlots.put(type, parkingSlots);
    }
}
