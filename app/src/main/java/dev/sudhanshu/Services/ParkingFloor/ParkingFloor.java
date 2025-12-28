package dev.sudhanshu.Services.ParkingFloor;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import dev.sudhanshu.Entities.ParkingSpot;
import dev.sudhanshu.Entities.ParkingTicket;
import dev.sudhanshu.Entities.Vehicle;
import dev.sudhanshu.Services.SpotAvailability.ISpotAvailabilityService;
import lombok.Getter;

public class ParkingFloor {
    private int spotLimit;
    private static int parkingFloorNoCounter = 1;

    private ISpotAvailabilityService spotAvailability;

    @Getter
    private int parkingFloorNo = parkingFloorNoCounter++;

    private Map<String, ParkingSpot> parkingSpots = new ConcurrentHashMap<>();

    public ParkingFloor(
        int spotLimit,
        ISpotAvailabilityService spotAvailability
    ) {
        this.spotLimit = spotLimit;
        this.spotAvailability = spotAvailability;
    }

    public ParkingTicket assignParkingSpot(Vehicle vehicle) {
        var spotId = spotAvailability.nextSpot();
        
        var spot = parkingSpots.get(spotId);

        spot.park(vehicle);

        return new ParkingTicket(
            this.parkingFloorNo,
            vehicle.getLicensePlate(),
            spotId,
            LocalDateTime.now()
        );
    }

    public void releaseParkingSpot(String spotId) {
        var spot = parkingSpots.get(spotId);   
        spot.unpark();
        
        this.spotAvailability.freeASpot(spotId);
    }

    public void addSpot(ParkingSpot spot) {
        if(this.parkingSpots.size() == this.spotLimit) return;

        var spotId = spot.getParkingSpotId();
        this.parkingSpots.put(
            spotId, 
            spot
        );

        this.spotAvailability.freeASpot(spotId);
    }

    public void removeSpot(String parkingSpotId) {
        this.parkingSpots.remove(parkingSpotId);
    }

    public boolean hasParkingSpot() {
        return this.spotAvailability.hasSpotAvailable();
    }
}
