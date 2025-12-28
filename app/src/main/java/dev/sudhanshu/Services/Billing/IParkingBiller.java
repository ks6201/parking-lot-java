package dev.sudhanshu.Services.Billing;

import dev.sudhanshu.Entities.ParkingTicket;

public interface IParkingBiller {
    double generateBill(ParkingTicket ticket);
}
