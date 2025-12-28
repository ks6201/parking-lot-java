package dev.sudhanshu.Services.SpotAvailability;

public interface ISpotAvailabilityService {
    String nextSpot();
    boolean hasSpotAvailable();
    void freeASpot(String parkingSpotId);
    void removeSpot(String parkingSpotId);
}