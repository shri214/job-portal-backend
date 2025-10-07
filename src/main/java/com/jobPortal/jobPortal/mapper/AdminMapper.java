package com.jobPortal.jobPortal.mapper;

import com.jobPortal.jobPortal.dto.AdminDto;
import com.jobPortal.jobPortal.dto.AdminLoginResDto;
import com.jobPortal.jobPortal.dto.AdminResDto;
import com.jobPortal.jobPortal.entity.UserEntity;
import com.jobPortal.jobPortal.enums.UserRole;
import org.springframework.stereotype.Component;

@Component
public class AdminMapper {

    // Convert Entity -> DTO
    public AdminDto toUserDto(UserEntity userEntity) {
        if (userEntity == null) {
            return null;
        }

        AdminDto dto = new AdminDto();
        dto.setFirstName(userEntity.getFirstName());
        dto.setLastName(userEntity.getLastName());
        dto.setEmail(userEntity.getEmail());
        dto.setPassword(userEntity.getPassword());
        dto.setRole(userEntity.getRole().toString());
        return dto;
    }

    // Convert DTO -> Entity
    public UserEntity toUserEntity(AdminDto userDto) {
        if (userDto == null) {
            return null;
        }
        String email = userDto.getEmail();
        String usernamePart = email.substring(0, email.indexOf("@"));

        UserEntity entity = new UserEntity(
                null,
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getEmail(),
                usernamePart,
                userDto.getPassword(),
                UserRole.ADMIN,
                true,
                false
        );

        return entity;
    }

    //convert entity to userResponse dto

    public AdminResDto toUserResponseEntity(UserEntity userEntity) {
        if (userEntity == null) {
            return null;
        }
        AdminResDto dto = new AdminResDto();
        dto.setFirstName(userEntity.getFirstName());
        dto.setLastName(userEntity.getLastName());
        dto.setEmail(userEntity.getEmail());
        dto.setRole(userEntity.getRole().toString());
        return dto;
    }

//    convert entity to login response dto

    public AdminLoginResDto toUserLoginResDto(String token, UserEntity userEntity) {
        if (userEntity == null) {
            return null;
        }
        AdminLoginResDto dto = new AdminLoginResDto();
        dto.setUserId(userEntity.getId());
        dto.setFirstName(userEntity.getFirstName());
        dto.setLastName(userEntity.getLastName());
        dto.setEmail(userEntity.getEmail());
        dto.setRole(String.valueOf(userEntity.getRole()));
        dto.setUpdatedAt(userEntity.getUpdatedAt());
        dto.setToken(token);
        return dto;

    }
}
