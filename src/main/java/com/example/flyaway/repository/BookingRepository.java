package com.example.flyaway.repository;

import com.example.flyaway.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);

    @Query("SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END FROM Booking b JOIN Flight f ON b.flightId = f.id WHERE b.userId = :userId AND f.departureTime < :arrival AND f.arrivalTime > :departure")
    boolean hasConflictingBooking(@Param("userId") Long userId, @Param("departure") LocalDateTime departure, @Param("arrival") LocalDateTime arrival);
}
