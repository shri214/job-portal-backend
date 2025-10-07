package com.jobPortal.jobPortal.services;

import com.jobPortal.jobPortal.dto.AdminDto;
import com.jobPortal.jobPortal.dto.AdminLoginReqDto;
import com.jobPortal.jobPortal.dto.AdminLoginResDto;
import com.jobPortal.jobPortal.dto.AdminResDto;

public interface AdminServiecs {
    AdminResDto createNewUser(AdminDto userDto, String adminSecretKeys);

    AdminLoginResDto loginUser(AdminLoginReqDto userLoginReqDto, String adminSecretKeys);
}
