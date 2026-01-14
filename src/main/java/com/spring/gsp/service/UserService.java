package com.spring.gsp.service;


import com.spring.gsp.dto.UserFilterDto;
import com.spring.gsp.dto.request.UserRequestDto;
import com.spring.gsp.dto.response.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface UserService {

    UserResponseDto create(UserRequestDto dto);

    UserResponseDto update(Long id, UserRequestDto dto);

    Page<UserResponseDto> getAll(UserFilterDto filter, Pageable pageable);

    UserResponseDto get(Long id);

}
