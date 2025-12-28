package dev.sudhanshu.Services.Billing;

import java.time.Duration;
import java.time.LocalDateTime;

import dev.sudhanshu.Entities.ParkingTicket;

public class HourlyBiller implements IParkingBiller {
    private static double HOURLY_PARKING_COST = 10;

    @Override
    public double generateBill(ParkingTicket ticket) {

        LocalDateTime exitTime = LocalDateTime.now();

        exitTime = exitTime.plusHours(2);

        Duration duration = Duration.between(
            ticket.getEntryTime(),
            exitTime
        );

        long hours = Math.max(1, (long) Math.ceil(duration.toMinutes() / 60.0));

        return hours * HOURLY_PARKING_COST;
    }
}
