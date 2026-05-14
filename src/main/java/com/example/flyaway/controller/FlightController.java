package com.example.flyaway.controller;

import com.example.flyaway.dto.FlightCreateDto;
import com.example.flyaway.dto.FlightDto;
import com.example.flyaway.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping("/create")
    public ResponseEntity<FlightDto> create(@Valid @RequestBody FlightCreateDto dto) {
        FlightDto response = flightService.createFlight(dto);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<FlightDto>> search(@RequestParam(required = false) String flightNumber,
                                                  @RequestParam(required = false) String airlineName) {
        List<FlightDto> response = flightService.searchFlights(flightNumber, airlineName);
        return ResponseEntity.ok(response);
    }
}
