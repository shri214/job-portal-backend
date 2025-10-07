package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminResDto {
    private String FirstName;
    private String lastName;
    private  String email;
    private String role;
}


