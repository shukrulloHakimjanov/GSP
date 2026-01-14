package com.spring.gsp.dto.response;


import com.spring.gsp.constant.enums.Gender;

import java.time.LocalDate;

public record UserResponseDto(

        Long id,
        String fullName,
        String address,
        String phoneNumber,
        String email,
        String photoUrl,
        String pinfl,
        Integer age,
        Gender gender,
        LocalDate issueDate,
        LocalDate expiryDate,
        String citizenship,
        LocalDate deathDate
) {
}
