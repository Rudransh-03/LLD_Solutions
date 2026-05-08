package ParkingLot.entity;

import ParkingLot.util.VehicleType;

import java.util.*;
import java.util.concurrent.PriorityBlockingQueue;

import static ParkingLot.util.ParkingSlotStatus.AVAILABLE;
import static ParkingLot.util.VehicleType.BIKE;
import static ParkingLot.util.VehicleType.CAR;

public class Floor {

    private int floorNum;
    private int twoWheelerSlots;
    private int fourWheelerSlots;
    private Map<VehicleType, PriorityBlockingQueue<ParkingSlot>> vehicleTypeVsParkingSlots;

    public Floor(int floorNum, int twoWheelerSlots, int fourWheelerSlots) {
        this.floorNum = floorNum;
        this.twoWheelerSlots = twoWheelerSlots;
        this.fourWheelerSlots = fourWheelerSlots;
        this.vehicleTypeVsParkingSlots = new HashMap<>();
        addParkingSlots(CAR, fourWheelerSlots);
        addParkingSlots(BIKE, twoWheelerSlots);
    }

    public int getFloorNum() {
        return floorNum;
    }

    public void setFloorNum(int floorNum) {
        this.floorNum = floorNum;
    }

    public int getTwoWheelerSlots() {
        return twoWheelerSlots;
    }

    public void setTwoWheelerSlots(int twoWheelerSlots) {
        this.twoWheelerSlots = twoWheelerSlots;
    }

    public int getFourWheelerSlots() {
        return fourWheelerSlots;
    }

    public void setFourWheelerSlots(int fourWheelerSlots) {
        this.fourWheelerSlots = fourWheelerSlots;
    }

    public Map<VehicleType, PriorityBlockingQueue<ParkingSlot>> getVehicleTypeVsParkingSlots() {
        return vehicleTypeVsParkingSlots;
    }

    public void setVehicleTypeVsParkingSlots(Map<VehicleType, PriorityBlockingQueue<ParkingSlot>> vehicleTypeVsParkingSlots) {
        this.vehicleTypeVsParkingSlots = vehicleTypeVsParkingSlots;
    }

    private void addParkingSlots(VehicleType vehicleType, int numSlots) {
        for(int i=0; i<numSlots; i++) {
            ParkingSlot slot = new ParkingSlot(i, vehicleType, AVAILABLE);
            PriorityBlockingQueue<ParkingSlot> slots;
            if(vehicleTypeVsParkingSlots.containsKey(vehicleType)) {
                slots = vehicleTypeVsParkingSlots.get(vehicleType);
            } else {
                slots = new PriorityBlockingQueue<>();
            }
            slots.add(slot);
            vehicleTypeVsParkingSlots.put(vehicleType, slots);
        }
    }
}
