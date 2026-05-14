package com.example.flyaway.controller;

import com.example.flyaway.dto.BookDto;
import com.example.flyaway.dto.BookResponseDto;
import com.example.flyaway.dto.BookingDto;
import com.example.flyaway.service.BookingService;
import com.example.flyaway.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserService userService;

    @PostMapping("/book")
    public ResponseEntity<BookResponseDto> book(@Valid @RequestBody BookDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Long userId = userService.getUserIdByEmail(email);
        BookResponseDto response = bookingService.bookFlight(userId, dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<BookingDto> getBooking(@PathVariable Long id) {
        BookingDto response = bookingService.getBooking(id);
        return ResponseEntity.ok(response);
    }
}
