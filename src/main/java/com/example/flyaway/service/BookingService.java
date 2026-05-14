package com.example.flyaway.service;

import com.example.flyaway.dto.BookDto;
import com.example.flyaway.dto.BookResponseDto;
import com.example.flyaway.dto.BookingDto;
import com.example.flyaway.exception.BadRequestException;
import com.example.flyaway.model.Booking;
import com.example.flyaway.model.Flight;
import com.example.flyaway.model.User;
import com.example.flyaway.repository.BookingRepository;
import com.example.flyaway.repository.FlightRepository;
import com.example.flyaway.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public BookResponseDto bookFlight(Long userId, BookDto dto) {
        Flight flight = flightRepository.findById(dto.getFlightId())
                .orElseThrow(() -> new BadRequestException("Flight not found"));

        if (flight.getAvailableSeats() <= 0) {
            throw new BadRequestException("No available seats");
        }

        LocalDateTime now = LocalDateTime.now();
        if (flight.getDepartureTime().isBefore(now)) {
            throw new BadRequestException("Cannot book past or in-transit flights");
        }

        // Check conflict
        if (bookingRepository.hasConflictingBooking(userId, flight.getDepartureTime(), flight.getArrivalTime())) {
            throw new BadRequestException("Conflicting booking");
        }

        // Decrement seats
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setFlightId(dto.getFlightId());
        booking.setBookingDate(now);

        booking = bookingRepository.save(booking);

        // Save file
        saveBookingFile(booking.getId(), userId, flight);

        BookResponseDto response = new BookResponseDto();
        response.setId(booking.getId());
        return response;
    }

    private void saveBookingFile(Long bookingId, Long userId, Flight flight) {
        User user = userRepository.findById(userId).orElseThrow();
        String content = String.format("Names: %s %s\nFlight Number: %s\nDeparture: %s\nArrival: %s",
                user.getFirstName(), user.getLastName(), flight.getFlightNumber(),
                flight.getDepartureTime().toString(), flight.getArrivalTime().toString());
        try {
            Files.write(Paths.get("flight_booking_email_" + bookingId + ".txt"), content.getBytes());
        } catch (IOException e) {
            // log error
        }
    }

    public BookingDto getBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Booking not found"));

        Flight flight = flightRepository.findById(booking.getFlightId()).orElseThrow();
        User user = userRepository.findById(booking.getUserId()).orElseThrow();

        BookingDto dto = new BookingDto();
        dto.setId(booking.getId());
        dto.setUserId(booking.getUserId());
        dto.setFlightId(booking.getFlightId());
        dto.setBookingDate(booking.getBookingDate());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setEstDepartureTime(flight.getDepartureTime());
        dto.setEstArrivalTime(flight.getArrivalTime());

        return dto;
    }
}
