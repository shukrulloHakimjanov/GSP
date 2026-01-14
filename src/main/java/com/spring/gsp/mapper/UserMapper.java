package com.spring.gsp.mapper;


import com.spring.gsp.dto.request.UserRequestDto;
import com.spring.gsp.dto.response.UserResponseDto;
import com.spring.gsp.entity.User;
import org.mapstruct.*;



@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    // Request DTO → Entity
    User toEntity(UserRequestDto dto);

    // Entity → Response DTO
    UserResponseDto toResponseDto(User user);

    // Update existing entity from Request DTO
    void updateEntityFromDto(UserRequestDto dto, @MappingTarget User user);
}
