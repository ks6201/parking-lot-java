# Parking Lot

## Class Diagram
![**Parking Lot**](./Docs/parking-lot.png)

---

## Code Example

```java
    var hourlyBiller = new HourlyBiller();
    var withTaxBiller = new TaxBiller(hourlyBiller);

    var parkingLot = new ParkingLot(withTaxBiller);

    var parkingFloor1 = new ParkingFloor(
        5,
        new SpotAvailabilityService()
    );

    parkingFloor1.addSpot(
        new ParkingSpot()
    );

    parkingFloor1.addSpot(
        new ParkingSpot()
    );

    parkingFloor1.addSpot(
        new ParkingSpot()
    );
    
    parkingFloor1.addSpot(
        new ParkingSpot()
    );

    parkingLot.addFloor(parkingFloor1);

    Vehicle car = new Vehicle(
            "Toyota",
            "Corolla",
            LocalDate.of(2025, 5, 10),
            "ABC123",
            VehicleType.CAR
    );

    var ticket = parkingLot.requestEntry(car);
    
    var cost = parkingLot.requestExit(ticket);
    
    System.out.println("For Toyota the parking cost: " + cost);
```