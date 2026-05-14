package com.example.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class FlightCreateDto {
    @NotBlank
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "Invalid flight number format")
    private String flightNumber;

    @NotBlank
    @JsonAlias("airline")
    private String airlineName;

    @NotNull
    @JsonAlias("departureTime")
    private OffsetDateTime estDepartureTime;

    @NotNull
    @JsonAlias("arrivalTime")
    private OffsetDateTime estArrivalTime;

    @Min(value = 1, message = "Available seats must be greater than 0")
    private int availableSeats;
}
