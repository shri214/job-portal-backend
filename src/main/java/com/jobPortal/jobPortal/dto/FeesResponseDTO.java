package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeesResponseDTO {
    private String id;
    private String paymentMode;
    private String[] mode;
    private Map<String, Object> applicationFees;
}
