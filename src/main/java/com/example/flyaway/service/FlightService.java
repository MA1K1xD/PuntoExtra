package com.example.flyaway.service;

import com.example.flyaway.dto.FlightCreateDto;
import com.example.flyaway.dto.FlightDto;
import com.example.flyaway.exception.BadRequestException;
import com.example.flyaway.model.Flight;
import com.example.flyaway.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public FlightDto createFlight(FlightCreateDto dto) {
        if (flightRepository.findByFlightNumber(dto.getFlightNumber()).isPresent()) {
            throw new BadRequestException("Flight number already exists");
        }

        if (!dto.getEstDepartureTime().isBefore(dto.getEstArrivalTime())) {
            throw new BadRequestException("Departure time must be before arrival time");
        }

        Flight flight = new Flight();
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setAirline(dto.getAirlineName());
        flight.setDepartureTime(dto.getEstDepartureTime().toLocalDateTime());
        flight.setArrivalTime(dto.getEstArrivalTime().toLocalDateTime());
        flight.setAvailableSeats(dto.getAvailableSeats());

        flight = flightRepository.save(flight);

        FlightDto response = new FlightDto();
        response.setId(flight.getId());
        response.setFlightNumber(flight.getFlightNumber());
        response.setAirlineName(flight.getAirline());
        response.setEstDepartureTime(flight.getDepartureTime());
        response.setEstArrivalTime(flight.getArrivalTime());
        response.setAvailableSeats(flight.getAvailableSeats());

        return response;
    }

    public List<FlightDto> searchFlights(String flightNumber, String airlineName) {
        List<Flight> flights = flightRepository.searchFlights(flightNumber, airlineName);

        return flights.stream().map(f -> {
            FlightDto dto = new FlightDto();
            dto.setId(f.getId());
            dto.setFlightNumber(f.getFlightNumber());
            dto.setAirlineName(f.getAirline());
            dto.setEstDepartureTime(f.getDepartureTime());
            dto.setEstArrivalTime(f.getArrivalTime());
            dto.setAvailableSeats(f.getAvailableSeats());
            return dto;
        }).collect(Collectors.toList());
    }
}
