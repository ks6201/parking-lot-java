package dev.sudhanshu.Services.Billing;

import dev.sudhanshu.Entities.ParkingTicket;

public class TaxBiller implements IParkingBiller {
    private static double TAX_PERCENTAGE = 18.0;

    private final IParkingBiller lastBiller;

    public TaxBiller(IParkingBiller lastBiller) {
        this.lastBiller = lastBiller;
    }

    @Override
    public double generateBill(ParkingTicket ticket) {
        var lastAmount = lastBiller.generateBill(ticket);
        var taxAmount = lastAmount * (TAX_PERCENTAGE / 100.0);
        var totalAmount = lastAmount + taxAmount;

        return totalAmount;
    }
}
