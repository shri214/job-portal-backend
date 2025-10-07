package com.jobPortal.jobPortal.services;

import com.jobPortal.jobPortal.dto.CreateJobRequestDTO;
import com.jobPortal.jobPortal.dto.JobResponseDTO;
import com.jobPortal.jobPortal.enums.ExamPattern;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface JobServices {

    JobResponseDTO createJob(CreateJobRequestDTO jobRequestDTO);

     JobResponseDTO getJobById(String jobId);

    Page<JobResponseDTO> getAllJobs(Pageable pageable);

    List<JobResponseDTO> searchJobsByName(String jobName);

    List<JobResponseDTO> getJobsByDepartment(String department);

    Page<JobResponseDTO> searchJobsWithEnumHandling(String searchTerm, Pageable pageable);

    JobResponseDTO updateJob(String jobId, CreateJobRequestDTO requestDTO);

    List<String> getJobNames(Pageable pageable);

    void deleteJob(String jobId);

    void activateJob(String jobId);

    void deactivateJob(String jobId);

    long getTotalJobCount();

}
