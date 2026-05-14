package com.example.flyaway.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class LoginDto {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;
}
