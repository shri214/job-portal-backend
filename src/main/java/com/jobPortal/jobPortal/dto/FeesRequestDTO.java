package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FeesRequestDTO {
    private String paymentMode;
    private List<String> mode=new ArrayList<>();
    private Map<String, Object> additionalFees;
}
