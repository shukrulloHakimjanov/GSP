package com.spring.gsp.service.impl;

import com.spring.gsp.dto.UserFilterDto;
import com.spring.gsp.dto.request.UserRequestDto;
import com.spring.gsp.dto.response.UserResponseDto;
import com.spring.gsp.entity.User;
import com.spring.gsp.exception.UserNotFoundException;
import com.spring.gsp.mapper.UserMapper;
import com.spring.gsp.repository.UserRepository;
import com.spring.gsp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponseDto create(UserRequestDto dto) {
        User user = userMapper.toEntity(dto);
        return userMapper.toResponseDto(userRepository.save(user));
    }

    @Override
    public UserResponseDto update(Long id, UserRequestDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        userMapper.updateEntityFromDto(dto, user);
        return userMapper.toResponseDto(userRepository.save(user));
    }
    @Override
    public Page<UserResponseDto> getAll(UserFilterDto filter, Pageable pageable) {
        return userRepository.findAllWithFilter(
                        filter.fullName(),
                        filter.pinfl(),
                        filter.gender(),
                        filter.citizenship(),
                        filter.deathDate(),
                        pageable
                )
                .map(userMapper::toResponseDto);
    }
    @Override
    public UserResponseDto get(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id.toString()));

        return userMapper.toResponseDto(user);
    }
}