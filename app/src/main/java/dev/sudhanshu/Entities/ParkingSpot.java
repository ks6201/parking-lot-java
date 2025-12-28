package dev.sudhanshu.Entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import dev.sudhanshu.Libs.ParkingSpotIdGenerator;
import lombok.AllArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpot {
    private Vehicle vehicle;

    @Getter
    private String parkingSpotId = ParkingSpotIdGenerator.generate();

    public ParkingSpot(ParkingSpot other) {
        this.vehicle = new Vehicle(other.vehicle);
        this.parkingSpotId = other.parkingSpotId;
    }

    public void park(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Vehicle unpark() {
        var vehicleCopy = vehicle;
        this.vehicle = null;

        return vehicleCopy;
    }

    public Vehicle getVehicle() {
        return new Vehicle(this.vehicle);
    }
}
