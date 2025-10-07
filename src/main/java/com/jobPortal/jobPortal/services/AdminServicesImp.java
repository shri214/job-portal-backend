package com.jobPortal.jobPortal.services;

import com.jobPortal.jobPortal.dto.AdminDto;
import com.jobPortal.jobPortal.dto.AdminLoginReqDto;
import com.jobPortal.jobPortal.dto.AdminLoginResDto;
import com.jobPortal.jobPortal.dto.AdminResDto;
import com.jobPortal.jobPortal.entity.UserEntity;
import com.jobPortal.jobPortal.enums.UserRole;
import com.jobPortal.jobPortal.exception.InvalidUserDataException;
import com.jobPortal.jobPortal.exception.UnauthorizedAccessException;
import com.jobPortal.jobPortal.exception.UserAccountDissabled;
import com.jobPortal.jobPortal.exception.UserAlreadyExistsException;
import com.jobPortal.jobPortal.mapper.AdminMapper;
import com.jobPortal.jobPortal.repository.UserRepository;
import com.jobPortal.jobPortal.filters.JwtServices;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminServicesImp implements AdminServiecs{

    private final UserRepository userRepository;

    @Value("${admin.secret.key}")
    private String adminSecretKey;

    @Value("${Sys_admin.secret.key}")
    private String superAdminSecretKey;

    private final BCryptPasswordEncoder passwordEncoder;

    private final AdminMapper adminMapper;

    private final AuthenticationManager authenticationManager;

    private final JwtServices jwtServices;

    public Authentication authentication(String userName, String password) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName, password));
        return authentication;
    }

    @Override
    @Transactional
    public AdminResDto createNewUser(AdminDto userDto, String adminSecretKeys) {
        if (!validateUser(userDto)) {
            throw new InvalidUserDataException("Invalid user data provided");
        }
        // Check for existing user by email
        validateExistingUser(userDto.getEmail());

        // Validate admin permissions before proceeding
        validateAdminPermissions(userDto.getRole(), adminSecretKeys);



        // Map DTO to Entity
        UserEntity userEntity = adminMapper.toUserEntity(userDto);

        if (userDto.getRole() != null) {
            try {
                userEntity.setRole(UserRole.valueOf(userDto.getRole()));
            } catch (IllegalArgumentException e) {
                throw new InvalidUserDataException("Invalid user role: " + userDto.getRole());
            }
        }

        // Encode password
        userEntity.setPassword(passwordEncoder.encode(userDto.getPassword()));



        // Set audit info
        userEntity.setUpdatedAt(Instant.now());
        userEntity.setCreatedBy(userDto.getEmail());
        userEntity.setLastModifiedBy(userDto.getEmail());

        // Save entity to DB
        UserEntity savedUser = userRepository.save(userEntity);

        // Return mapped DTO
        return adminMapper.toUserResponseEntity(savedUser);
    }

    @Override
    public AdminLoginResDto loginUser(AdminLoginReqDto userLoginReqDto, String adminSecretKeys) {
        String[] part = userLoginReqDto.getUserName().split("@");
        String u = part[0];
        Optional<UserEntity> optionalUserEntity = userRepository.findByUserName(u);
        if (optionalUserEntity.isPresent()) {
            UserEntity existingUser = getUser(adminSecretKeys, optionalUserEntity, adminSecretKey, superAdminSecretKey);

            Authentication a = authentication(existingUser.getUserName(), userLoginReqDto.getPassword());
            if (a.isAuthenticated()) {

                System.out.println("user id " + existingUser.getId());
                return adminMapper.toUserLoginResDto(jwtServices.getJsonToken(existingUser.getUserName()), existingUser);
            }
            throw new RuntimeException("Login failed: invalid credentials.");
        } else {
            throw new RuntimeException("Login failed: user not found.");

        }
    }

    private static UserEntity getUser(String adminSecretKeys, Optional<UserEntity> optionalUserEntity,
                                      String adminSecretKey, String superAdminSecretKey) {
        UserEntity existingUser = optionalUserEntity.get();

        if(!existingUser.getIsActive())
            throw new UserAccountDissabled("Account disabled contact to the admin");

        boolean isAdminUser = existingUser.getRole().equals(UserRole.ADMIN) ||
                existingUser.getRole().equals(UserRole.ROLE_SYS_ADMIN);

        if (isAdminUser) {
            if (existingUser.getRole().equals(UserRole.ADMIN)) {
                // Check only admin key
                if (adminSecretKeys == null || !adminSecretKeys.equals(adminSecretKey)) {
                    throw new UnauthorizedAccessException("Admin key not valid");
                }
            } else if (existingUser.getRole().equals(UserRole.ROLE_SYS_ADMIN)) {
                // Check only super admin key
                if (adminSecretKeys == null || !adminSecretKeys.equals(superAdminSecretKey)) {
                    throw new UnauthorizedAccessException("Super admin key not valid");
                }
            }
        }
        return existingUser;
    }

    private boolean validateUser(AdminDto user) {
        if (user == null) return false;

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) return false;
        if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) return false;
        if (user.getPassword() == null || user.getPassword().length() < 8) return false;

        // Email regex check
        return user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private void validateExistingUser(String email) {
        Optional<UserEntity> existingUserByEmail = userRepository.findByEmail(email);
        if (existingUserByEmail.isPresent()) {
            throw new UserAlreadyExistsException("User with email '" + email + "' already exists");
        }
    }

    private void validateAdminPermissions(String role, String providedKey) {
        if ("ADMIN".equalsIgnoreCase(role)) {
            if (providedKey == null || !providedKey.equals(adminSecretKey)) {
                throw new UnauthorizedAccessException("Invalid or missing admin authorization key");
            }
        }

        if ("ROLE_SYS_ADMIN".equalsIgnoreCase(role)) {
            if (providedKey == null || !providedKey.equals(superAdminSecretKey)) {
                throw new UnauthorizedAccessException("Invalid or missing super admin authorization key");
            }
        }
    }
}
