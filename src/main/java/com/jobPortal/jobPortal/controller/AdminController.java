package com.jobPortal.jobPortal.controller;

import com.jobPortal.jobPortal.dto.AdminDto;
import com.jobPortal.jobPortal.dto.AdminLoginReqDto;
import com.jobPortal.jobPortal.dto.AdminLoginResDto;
import com.jobPortal.jobPortal.dto.AdminResDto;
import com.jobPortal.jobPortal.services.AdminServiecs;
import com.jobPortal.jobPortal.utility.UserValidationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/job_portal/api/v1/admin/credentials")
public class AdminController {

    private final AdminServiecs adminServiecs;
    private final UserValidationUtil util;

    @GetMapping
    public String health() {
        return "Ok";
    }

    @PostMapping("/signUp")
    public ResponseEntity<Map<String, Object>> createAdmin(@RequestBody AdminDto adminDto,
                                                           @RequestHeader(value = "Admin-Authorization") String adminKey) {
        try {
            AdminResDto createdAdmin = adminServiecs.createNewUser(adminDto, adminKey);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "admin created successfully");
            response.put("timeStamp", Instant.now());
            response.put("admin", createdAdmin);

            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            throw e;
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(@RequestBody AdminLoginReqDto userLoginReqDto,
                                                         @RequestHeader(value = "Admin-Authorization") String adminKey) {
        try {
            log.info("login user with username: {}", userLoginReqDto.getUserName());
            AdminLoginResDto userLoginResDto = adminServiecs.loginUser(userLoginReqDto, adminKey);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "User login successfully");
            response.put("timestamp", Instant.now());
            response.put("user", userLoginResDto);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (Exception e) {
            log.error("Error creating user: {}", e.getMessage());
            throw e;
        }
    }

}
