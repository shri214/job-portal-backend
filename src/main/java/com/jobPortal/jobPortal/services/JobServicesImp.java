package com.jobPortal.jobPortal.services;

import com.jobPortal.jobPortal.dto.CreateJobRequestDTO;
import com.jobPortal.jobPortal.dto.JobResponseDTO;
import com.jobPortal.jobPortal.entity.JobEntity;
import com.jobPortal.jobPortal.enums.ExamPattern;
import com.jobPortal.jobPortal.exception.ResourcesNotFoundException;
import com.jobPortal.jobPortal.mapper.JobMapper;
import com.jobPortal.jobPortal.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class JobServicesImp implements JobServices {

    private final JobRepository jobRepository;
    private final JobMapper jobMapper;

    @Transactional
    @Override
    public JobResponseDTO createJob(CreateJobRequestDTO requestDTO) {
        log.info("Creating new job: {}", requestDTO.getJobName());
        if (requestDTO.getNotificationNumber() != null) {
            boolean exists = jobRepository.findByNotificationNumberAndIsActiveTrueAndDeletedFalse(
                    requestDTO.getNotificationNumber()).isPresent();
            if (exists) {
                throw new IllegalArgumentException("Job with notification number already exists: " +
                        requestDTO.getNotificationNumber());
            }
        }

        JobEntity jobEntity = jobMapper.toEntity(requestDTO);
        JobEntity savedJob = jobRepository.save(jobEntity);

        log.info("Job created successfully with ID: {}", savedJob.getId());
        return jobMapper.toResponseDTO(savedJob);
    }

    @Transactional(readOnly = true)
    @Override
    public JobResponseDTO getJobById(String jobId) {
        log.info("Fetching job with ID: {}", jobId);

        JobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourcesNotFoundException("Job not found with ID: " + jobId));

        return jobMapper.toResponseDTO(job);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<JobResponseDTO> getAllJobs(Pageable pageable) {
        log.info("Fetching all active jobs with pagination");

        Page<JobEntity> jobs = jobRepository.findByIsActiveTrueAndDeletedFalse(pageable);
        return jobs.map(jobMapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    @Override
    public List<JobResponseDTO> searchJobsByName(String jobName) {
        log.info("Searching jobs by name: {}", jobName);

        List<JobEntity> jobs = jobRepository
                .findByJobNameContainingIgnoreCaseAndIsActiveTrueAndDeletedFalse(jobName);

        return jobs.stream()
                .map(jobMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Override
    public List<JobResponseDTO> getJobsByDepartment(String department) {
        log.info("Fetching jobs by department: {}", department);

        List<JobEntity> jobs = jobRepository.findByDepartmentAndIsActiveTrueAndDeletedFalse(department);
        return jobs.stream()
                .map(jobMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Override
    public Page<JobResponseDTO> searchJobsWithEnumHandling(String searchTerm, Pageable pageable) {
        log.info("Searching jobs with search term: {}", searchTerm);

        // Try to match enum
        ExamPattern matchedPattern = null;
        try {
            matchedPattern = ExamPattern.valueOf(searchTerm.toUpperCase().replace(" ", "_"));
        } catch (IllegalArgumentException e) {
            // Not a valid enum, continue with null
        }

        Page<JobEntity> jobs;
        if (matchedPattern != null) {
            // Search with enum included
            jobs = jobRepository.searchJobsWithEnum(searchTerm, matchedPattern, pageable);
        } else {
            // Search without enum
            jobs = jobRepository.searchJobsWithoutEnum(searchTerm, pageable);
        }

        return jobs.map(jobMapper::toResponseDTO);
    }

    @Transactional
    @Override
    public JobResponseDTO updateJob(String jobId, CreateJobRequestDTO requestDTO) {
        log.info("Updating job with ID: {}", jobId);

        JobEntity existingJob = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourcesNotFoundException("Job not found with ID: " + jobId));

        JobEntity entity = jobMapper.toUpdateEntity(requestDTO, existingJob);
        JobEntity savedJob = jobRepository.save(entity);

        log.info("Job created successfully with ID: {}", savedJob.getId());

        return jobMapper.toResponseDTO(savedJob);
    }

    @Override
    public List<String> getJobNames(Pageable pageable) {
        log.info("Fetching job names with pagination");
        Page<String> jobNamesPage = jobRepository.findJobNames(pageable);
        return jobNamesPage.getContent();
    }

    @Transactional
    @Override
    public void deleteJob(String jobId) {
        log.info("Soft deleting job with ID: {}", jobId);

        JobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourcesNotFoundException("Job not found with ID: " + jobId));

        job.setDeleted(true);
        job.setIsActive(false);
        jobRepository.save(job);

        log.info("Job soft deleted: {}", jobId);
    }

    @Override
    public void activateJob(String jobId) {
        log.info("Activating job with ID: {}", jobId);

        JobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourcesNotFoundException("Job not found with ID: " + jobId));

        job.setIsActive(true);
        jobRepository.save(job);

        log.info("Job activated: {}", jobId);
    }

    @Override
    public void deactivateJob(String jobId) {
        log.info("Deactivating job with ID: {}", jobId);

        JobEntity job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourcesNotFoundException("Job not found with ID: " + jobId));

        job.setIsActive(false);
        jobRepository.save(job);

        log.info("Job deactivated: {}", jobId);
    }

    @Transactional(readOnly = true)
    @Override
    public long getTotalJobCount() {
        return jobRepository.countByIsActiveTrueAndDeletedFalse();
    }
}
