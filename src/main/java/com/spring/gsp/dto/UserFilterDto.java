package com.spring.gsp.dto;


import com.spring.gsp.constant.enums.Gender;

import java.time.LocalDate;

public record UserFilterDto(
        String fullName,
        String pinfl,
        Gender gender,
        String citizenship,
        LocalDate deathDate
) {
}