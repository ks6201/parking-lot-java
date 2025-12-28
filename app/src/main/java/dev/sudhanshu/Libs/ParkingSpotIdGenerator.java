package dev.sudhanshu.Libs;

public class ParkingSpotIdGenerator {
    private static int idCounter = 0;
    
    public static String generate() {
        return "PARKINGSPOT" + Integer.toString(++idCounter);
    }
}
