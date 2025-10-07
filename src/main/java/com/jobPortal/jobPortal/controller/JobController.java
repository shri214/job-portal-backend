package com.jobPortal.jobPortal.controller;

import com.jobPortal.jobPortal.dto.ApiResponse;
import com.jobPortal.jobPortal.dto.JobResponseDTO;
import com.jobPortal.jobPortal.dto.ListApiResponse;
import com.jobPortal.jobPortal.dto.PagedApiResponse;
import com.jobPortal.jobPortal.services.JobServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/job_portal/api/v1/job")
public class JobController {

    private final JobServices jobServices;

    @GetMapping("/{jobId}")
    public ResponseEntity<ApiResponse<JobResponseDTO>> getJobById(@PathVariable String jobId) {
        log.info("Received request to fetch job with ID: {}", jobId);

        JobResponseDTO job = jobServices.getJobById(jobId);

        ApiResponse<JobResponseDTO> response = ApiResponse.<JobResponseDTO>builder()
                .success(true)
                .message("Job fetched successfully")
                .data(job)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<PagedApiResponse<JobResponseDTO>> getAllJob(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedAt").descending());
        Page<JobResponseDTO> jobEntities = jobServices.getAllJobs(pageable);

        PagedApiResponse<JobResponseDTO> response = PagedApiResponse.<JobResponseDTO>builder()
                .success(true)
                .message("Jobs fetched successfully")
                .data(jobEntities.getContent())
                .pagination(PagedApiResponse.PaginationInfo.builder()
                        .currentPage(jobEntities.getNumber())
                        .pageSize(jobEntities.getSize())
                        .totalElements(jobEntities.getTotalElements())
                        .totalPages(jobEntities.getTotalPages())
                        .hasNext(jobEntities.hasNext())
                        .hasPrevious(jobEntities.hasPrevious())
                        .build())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/searchJobs")
    public ResponseEntity<PagedApiResponse<JobResponseDTO>> searchJobs(
            @RequestParam String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedAt").descending());
        Page<JobResponseDTO> jobEntities = jobServices.searchJobsWithEnumHandling(searchTerm, pageable);
        PagedApiResponse<JobResponseDTO> response = PagedApiResponse.<JobResponseDTO>builder()
                .success(true)
                .message("Jobs fetched successfully")
                .data(jobEntities.getContent())
                .pagination(PagedApiResponse.PaginationInfo.builder()
                        .currentPage(jobEntities.getNumber())
                        .pageSize(jobEntities.getSize())
                        .totalPages(jobEntities.getTotalPages())
                        .hasNext(jobEntities.hasNext())
                        .hasPrevious(jobEntities.hasPrevious())
                        .build())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getJobNames")
    public ResponseEntity<ListApiResponse<String>> getJobNames(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedAt").descending());
        List<String> jobNames = jobServices.getJobNames(pageable);

        ListApiResponse<String> response = ListApiResponse.<String>builder()
                .success(true)
                .message(jobNames.isEmpty()
                        ? "No job names found"
                        : "Job names fetched successfully")
                .data(jobNames)
                .timestamp(System.currentTimeMillis())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/searchJobsByName")
    public ResponseEntity<ListApiResponse<JobResponseDTO>> searchJobsByName(
            @RequestParam(required = false) String jobName
    ) {
        if (jobName == null || jobName.trim().isEmpty()) {
            ListApiResponse<JobResponseDTO> response = ListApiResponse.<JobResponseDTO>builder()
                    .success(false)
                    .message("Job name parameter is required")
                    .data(Collections.emptyList())
                    .timestamp(System.currentTimeMillis())
                    .build();
            return ResponseEntity.badRequest().body(response);
        }

        log.info("Searching by jobName: {}", jobName);
        List<JobResponseDTO> jobs = jobServices.searchJobsByName(jobName.trim());

        ListApiResponse<JobResponseDTO> response = ListApiResponse.<JobResponseDTO>builder()
                .success(true)
                .message(jobs.isEmpty()
                        ? "No jobs found matching: " + jobName
                        : "Jobs fetched successfully")
                .data(jobs)
                .timestamp(System.currentTimeMillis())
                .build();

        return ResponseEntity.ok(response);
    }
}
