package ParkingLot.entity;

import ParkingLot.util.ParkingSlotStatus;
import ParkingLot.util.VehicleType;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingSlot implements Comparable<ParkingSlot> {

    private int slotId;
    private VehicleType vehicleType;
    private ParkingSlotStatus slotStatus;

    public ParkingSlot(int slotId, VehicleType vehicleType, ParkingSlotStatus slotStatus) {
        this.slotId = slotId;
        this.vehicleType = vehicleType;
        this.slotStatus = slotStatus;
    }

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public ParkingSlotStatus getSlotStatus() {
        return slotStatus;
    }

    public void setSlotStatus(ParkingSlotStatus slotStatus) {
        this.slotStatus = slotStatus;
    }

    @Override
    public int compareTo(ParkingSlot o) {
        return this.slotId - o.slotId;
    }
}
