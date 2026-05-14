package com.example.flyaway.repository;

import com.example.flyaway.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);

    @Query("SELECT f FROM Flight f WHERE (:flightNumber IS NULL OR LOWER(f.flightNumber) LIKE LOWER(CONCAT('%', :flightNumber, '%'))) AND (:airlineName IS NULL OR LOWER(f.airline) LIKE LOWER(CONCAT('%', :airlineName, '%')))")
    List<Flight> searchFlights(String flightNumber, String airlineName);
}
