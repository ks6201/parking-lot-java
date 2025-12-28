package dev.sudhanshu.Entities;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ParkingTicket {
    private int floorNo;
    private String licensePlate;
    private String parkingSpotId;
    private LocalDateTime entryTime;
}
