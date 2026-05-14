package com.example.flyaway.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserRegisterDto {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "[A-Z][a-z]*", message = "First name must start with a capital letter")
    private String firstName;

    @NotBlank
    @Pattern(regexp = "[A-Z][a-z]*", message = "Last name must start with a capital letter")
    private String lastName;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = ".*[a-zA-Z].*", message = "Password must contain at least one letter")
    @Pattern(regexp = ".*\\d.*", message = "Password must contain at least one number")
    private String password;
}
