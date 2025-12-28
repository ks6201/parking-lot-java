package dev.sudhanshu.Services.SpotAvailability;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class SpotAvailabilityService implements ISpotAvailabilityService {
    private Queue<String> availableSpots = new ConcurrentLinkedQueue<>();

    @Override
    public String nextSpot() {
        return this.availableSpots.poll();
    }

    @Override
    public boolean hasSpotAvailable() {
        return this.availableSpots.size() > 0;
    }

    @Override
    public void freeASpot(String parkingSpotId) {
        this.availableSpots.add(parkingSpotId);
    }

    @Override
    public void removeSpot(String parkingSpotId) {
        availableSpots.remove(parkingSpotId);
    }

}
