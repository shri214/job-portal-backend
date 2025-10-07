package com.jobPortal.jobPortal.controller;

import com.jobPortal.jobPortal.dto.ApiResponse;
import com.jobPortal.jobPortal.dto.CreateJobRequestDTO;
import com.jobPortal.jobPortal.dto.JobResponseDTO;
import com.jobPortal.jobPortal.services.JobServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/job_portal/api/v1/admin/panel")
public class AdminPanelController {

    private final JobServices jobServices;

    @PreAuthorize("hasRole('ADMIN') or hasRole('ROLE_SYS_ADMIN')")
    @PostMapping("/createJob")
    public ResponseEntity<ApiResponse<JobResponseDTO>> createJob(
            @Valid @RequestBody CreateJobRequestDTO requestDTO) {

        log.info("Received request to create job: {}", requestDTO.getJobName());

        JobResponseDTO createdJob = jobServices.createJob(requestDTO);

        ApiResponse<JobResponseDTO> response = ApiResponse.<JobResponseDTO>builder()
                .success(true)
                .message("Job created successfully")
                .data(createdJob)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{jobId}")
    public ResponseEntity<ApiResponse<JobResponseDTO>> updateJob(
            @PathVariable String jobId,
            @Valid @RequestBody CreateJobRequestDTO requestDTO) {

        log.info("Received request to update job with ID: {}", jobId);

        JobResponseDTO updatedJob = jobServices.updateJob(jobId, requestDTO);

        ApiResponse<JobResponseDTO> response = ApiResponse.<JobResponseDTO>builder()
                .success(true)
                .message("Job updated successfully")
                .data(updatedJob)
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{jobId}")
    public ResponseEntity<ApiResponse<Void>> deleteJob(@PathVariable String jobId) {
        log.info("Received request to delete job with ID: {}", jobId);

        jobServices.deleteJob(jobId);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Job deleted successfully")
                .build();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{jobId}/activate")
    public ResponseEntity<ApiResponse<Void>> activateJob(@PathVariable String jobId) {
        log.info("Received request to activate job with ID: {}", jobId);

        jobServices.activateJob(jobId);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Job activated successfully")
                .build();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{jobId}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivateJob(@PathVariable String jobId) {
        log.info("Received request to deactivate job with ID: {}", jobId);

        jobServices.deactivateJob(jobId);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(true)
                .message("Job deactivated successfully")
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> getTotalJobCount() {
        long count = jobServices.getTotalJobCount();

        ApiResponse<Long> response = ApiResponse.<Long>builder()
                .success(true)
                .message("Total job count fetched successfully")
                .data(count)
                .build();

        return ResponseEntity.ok(response);
    }
}
