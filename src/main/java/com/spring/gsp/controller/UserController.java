package com.spring.gsp.controller;

import com.spring.gsp.constant.enums.Gender;
import com.spring.gsp.dto.UserFilterDto;
import com.spring.gsp.dto.request.UserRequestDto;
import com.spring.gsp.dto.response.UserResponseDto;
import com.spring.gsp.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponseDto create(@RequestBody @Valid UserRequestDto dto) {
        return userService.create(dto);
    }

    @PutMapping("/{id}")
    public UserResponseDto update(@PathVariable Long id, @RequestBody @Valid UserRequestDto dto) {
        return userService.update(id, dto);
    }

    @GetMapping
    public Page<UserResponseDto> getAll(@RequestParam(required = false) String pinfl, @RequestParam(required = false) Gender gender, @RequestParam(required = false) String citizenship, @RequestParam(required = false) String firstName, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate deathDate, Pageable pageable) {
        UserFilterDto filter = new UserFilterDto(firstName, pinfl, gender, citizenship, deathDate);

        return userService.getAll(filter, pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(userService.get(id));
    }
}
