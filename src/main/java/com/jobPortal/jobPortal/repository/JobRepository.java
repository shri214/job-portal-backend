package com.jobPortal.jobPortal.repository;

import com.jobPortal.jobPortal.entity.JobEntity;
import com.jobPortal.jobPortal.enums.ExamPattern;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<JobEntity, String> {
    // Find active jobs
    Page<JobEntity> findByIsActiveTrueAndDeletedFalse(Pageable pageable);

    // Find by job name
    List<JobEntity> findByJobNameContainingIgnoreCaseAndIsActiveTrueAndDeletedFalse(String jobName);

    // Find by department
    List<JobEntity> findByDepartmentAndIsActiveTrueAndDeletedFalse(String department);

    // Find by exam pattern
    List<JobEntity> findByExamPatternAndIsActiveTrueAndDeletedFalse(ExamPattern examPattern);

    // Find by notification number
    Optional<JobEntity> findByNotificationNumberAndIsActiveTrueAndDeletedFalse(String notificationNumber);

    // Search with multiple criteria
    @Query("SELECT DISTINCT j FROM JobEntity j WHERE " +
            "j.isActive = true AND j.deleted = false AND " +
            "(LOWER(j.jobName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(j.department) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "j.examPattern = :examPattern)")
    Page<JobEntity> searchJobsWithEnum(@Param("searchTerm") String searchTerm,
                                       @Param("examPattern") ExamPattern examPattern,
                                       Pageable pageable);

    @Query("SELECT DISTINCT j FROM JobEntity j WHERE " +
            "j.isActive = true AND j.deleted = false AND " +
            "(LOWER(j.jobName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(j.department) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<JobEntity> searchJobsWithoutEnum(@Param("searchTerm") String searchTerm, Pageable pageable);


    @Query("SELECT j.jobName FROM JobEntity j WHERE " +
            "j.isActive = true AND j.deleted = false")
    Page<String> findJobNames(Pageable pageable);


    // Count active jobs
    long countByIsActiveTrueAndDeletedFalse();

    // Find jobs with vacancy details
    @Query("SELECT j FROM JobEntity j WHERE j.vacancy IS NOT NULL AND j.isActive = true AND j.deleted = false")
    List<JobEntity> findJobsWithVacancies();
}
