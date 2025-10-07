package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ImpDateRequestDTO {

    private String startDate;
    private String lastDate;
    private Boolean isExtended;
    private String extendedDate;
    private Map<String, Object> additionalDates;
}
