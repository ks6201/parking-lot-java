package dev.sudhanshu;

import java.util.ArrayList;
import java.util.List;

import dev.sudhanshu.Entities.ParkingTicket;
import dev.sudhanshu.Entities.Vehicle;
import dev.sudhanshu.Services.Billing.IParkingBiller;
import dev.sudhanshu.Services.ParkingFloor.ParkingFloor;
import lombok.Getter;
import lombok.Setter;

public class ParkingLot {
    @Getter
    @Setter
    private IParkingBiller biller;
    private List<ParkingFloor> parkingFloors = new ArrayList<>();

    public ParkingLot(
        IParkingBiller biller        
    ) {
        this.biller = biller;
    }

    public void addFloor(ParkingFloor floor) {
        this.parkingFloors.add(floor);
    }

    public ParkingTicket requestEntry(Vehicle vehicle) {
        ParkingTicket ticket = null;
        
        for(var floor : parkingFloors) {
            if(!floor.hasParkingSpot()) continue;
            ticket = floor.assignParkingSpot(vehicle);
        }

        return ticket;
    }

    public double requestExit(ParkingTicket ticket) {
        var floor = this.parkingFloors.get(ticket.getFloorNo() - 1);
        floor.releaseParkingSpot(ticket.getParkingSpotId());
    
        double cost = this.biller.generateBill(ticket);

        return cost;
    }
}
