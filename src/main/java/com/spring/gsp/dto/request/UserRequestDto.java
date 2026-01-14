package com.spring.gsp.dto.request;

import com.spring.gsp.constant.enums.Gender;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UserRequestDto(

        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Address is required")
        String address,

        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^\\+?[0-9]{9,15}$",
                message = "Phone number must be valid"
        )
        String phoneNumber,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,

        @Size(max = 500, message = "Photo URL is too long")
        String photoUrl,

        @NotBlank(message = "PINFL is required")
        @Size(min = 14, max = 14, message = "PINFL must contain exactly 14 characters")
        String pinfl,

        @NotNull(message = "Age is required")
        @Min(value = 0, message = "Age must be positive")
        @Max(value = 150, message = "Age must be realistic")
        Integer age,

        @NotNull(message = "Gender is required")
        Gender gender,

        @NotNull(message = "Issue date is required")
        @PastOrPresent(message = "Issue date cannot be in the future")
        LocalDate issueDate,

        @NotNull(message = "Expiry date is required")
        @Future(message = "Expiry date must be in the future")
        LocalDate expiryDate,

        @NotBlank(message = "Citizenship is required")
        String citizenship,

        LocalDate deathDate
) {
}
