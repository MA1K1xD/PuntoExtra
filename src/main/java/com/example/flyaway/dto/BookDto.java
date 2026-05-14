package com.example.flyaway.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookDto {
    @NotNull
    private Long flightId;
}
