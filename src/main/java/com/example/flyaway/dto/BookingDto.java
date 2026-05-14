package com.example.flyaway.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BookingDto {
    private Long id;
    private Long userId;
    private Long flightId;
    private LocalDateTime bookingDate;
    private String firstName;
    private String lastName;
    private String flightNumber;
    private LocalDateTime estDepartureTime;
    private LocalDateTime estArrivalTime;
}
