package dev.sudhanshu.Entities;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
    private String make;
    private String model;
    private LocalDate year;
    private String licensePlate;
    private VehicleType vehicleType;
    
    
    public Vehicle(Vehicle other) {
        this.make = other.make;
        this.model = other.model;
        this.year = other.year;
        this.licensePlate = other.licensePlate;
        this.vehicleType = other.vehicleType;
    }
}
