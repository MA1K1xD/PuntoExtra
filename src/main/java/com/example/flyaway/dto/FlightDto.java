package com.example.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FlightDto {
    private Long id;
    private String flightNumber;

    @JsonAlias("airline")
    private String airlineName;

    @JsonAlias("departureTime")
    private LocalDateTime estDepartureTime;

    @JsonAlias("arrivalTime")
    private LocalDateTime estArrivalTime;

    private int availableSeats;
}
