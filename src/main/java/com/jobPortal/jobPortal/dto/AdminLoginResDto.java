package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminLoginResDto {
    private String FirstName;
    private String LastName;
    private String email;
    private String role;
    private String Token;
    private String userId;
    private Instant updatedAt;
}
