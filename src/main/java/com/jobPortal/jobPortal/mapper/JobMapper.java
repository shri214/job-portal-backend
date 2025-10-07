package com.jobPortal.jobPortal.mapper;

import com.jobPortal.jobPortal.dto.*;
import com.jobPortal.jobPortal.entity.*;
import com.jobPortal.jobPortal.utility.UserValidationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class JobMapper {

    private final UserValidationUtil util;

    public JobEntity toEntity(CreateJobRequestDTO dto) {
        if (dto == null) return null;

        JobEntity job = new JobEntity();
        job.setJobName(dto.getJobName());
        job.setJobDescription(dto.getJobDescription());
        job.setNotificationNumber(dto.getNotificationNumber());
        job.setDepartment(dto.getDepartment());
        job.setOrganization(dto.getOrganization());
        job.setExamPattern(dto.getExamPattern());
        job.setSources(dto.getSources());
        job.setUpdatedAt(Instant.now());
        job.setLastModifiedBy(util.getCurrentUsername());
        job.setCreatedBy(util.getCurrentUsername());


        if (dto.getImpDateRequestDTO() != null) {
            ImpDateEntity impDate = toEntity(dto.getImpDateRequestDTO());
            impDate.setJob(job);
            job.setImpDate(impDate);
        }

        if (dto.getFeesRequestDTO() != null) {
            FeesEntity fees = toEntity(dto.getFeesRequestDTO());
            fees.setJob(job);
            job.setFees(fees);
        }

        if (dto.getAgeLimitRequestDTO() != null) {
            AgeLimitEntity ageLimit = toEntity(dto.getAgeLimitRequestDTO());
            ageLimit.setJob(job);
            job.setAgeLimit(ageLimit);
        }

        if (dto.getVacancyRequestDTO() != null) {
            VacancyEntity vacancy = toEntity(dto.getVacancyRequestDTO());
            vacancy.setJob(job);
            job.setVacancy(vacancy);
        }

        return job;
    }

    public JobResponseDTO toResponseDTO(JobEntity entity) {
        if (entity == null) return null;

        return JobResponseDTO.builder()
                .id(entity.getId())
                .jobName(entity.getJobName())
                .jobDescription(entity.getJobDescription())
                .notificationNumber(entity.getNotificationNumber())
                .department(entity.getDepartment())
                .organization(entity.getOrganization())
                .examPattern(entity.getExamPattern())
                .isActive(entity.getIsActive())
                .sources(entity.getSources())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .importantDates(toResponseDTO(entity.getImpDate()))
                .fees(toResponseDTO(entity.getFees()))
                .ageLimit(toResponseDTO(entity.getAgeLimit()))
                .vacancy(toResponseDTO(entity.getVacancy()))
                .build();
    }

    public JobEntity toUpdateEntity(CreateJobRequestDTO requestDTO, JobEntity existingJob) {
        if (requestDTO == null || existingJob == null) return existingJob;

        existingJob.setJobName(requestDTO.getJobName());
        existingJob.setJobDescription(requestDTO.getJobDescription());
        existingJob.setNotificationNumber(requestDTO.getNotificationNumber());
        existingJob.setDepartment(requestDTO.getDepartment());
        existingJob.setOrganization(requestDTO.getOrganization());
        existingJob.setExamPattern(requestDTO.getExamPattern());
        existingJob.setSources(requestDTO.getSources());
        existingJob.setUpdatedAt(Instant.now());
        existingJob.setLastModifiedBy(util.getCurrentUsername());

        if (requestDTO.getImpDateRequestDTO() != null) {
            if (existingJob.getImpDate() != null) {
                updateImpDateEntity(existingJob.getImpDate(), requestDTO.getImpDateRequestDTO());
            } else {
                ImpDateEntity newImpDate = toEntity(requestDTO.getImpDateRequestDTO());
                newImpDate.setJob(existingJob);
                existingJob.setImpDate(newImpDate);
            }
        }

        if (requestDTO.getFeesRequestDTO() != null) {
            if (existingJob.getFees() != null) {
                updateFeesEntity(existingJob.getFees(), requestDTO.getFeesRequestDTO());
            } else {
                FeesEntity newFees = toEntity(requestDTO.getFeesRequestDTO());
                newFees.setJob(existingJob);
                existingJob.setFees(newFees);
            }
        }

        if (requestDTO.getAgeLimitRequestDTO() != null) {
            if (existingJob.getAgeLimit() != null) {
                updateAgeLimitEntity(existingJob.getAgeLimit(), requestDTO.getAgeLimitRequestDTO());
            } else {
                AgeLimitEntity newAgeLimit = toEntity(requestDTO.getAgeLimitRequestDTO());
                newAgeLimit.setJob(existingJob);
                existingJob.setAgeLimit(newAgeLimit);
            }
        }

        if (requestDTO.getVacancyRequestDTO() != null) {
            if (existingJob.getVacancy() != null) {
                updateVacancyEntity(existingJob.getVacancy(), requestDTO.getVacancyRequestDTO());
            } else {
                VacancyEntity newVacancy = toEntity(requestDTO.getVacancyRequestDTO());
                newVacancy.setJob(existingJob);
                existingJob.setVacancy(newVacancy);
            }
        }

        return existingJob;
    }

    // Update mapping methods
    private void updateImpDateEntity(ImpDateEntity entity, ImpDateRequestDTO dto) {
        if (entity == null || dto == null) return;

        entity.setStartDate(dto.getStartDate());
        entity.setLastDate(dto.getLastDate());
        entity.setIsExtended(dto.getIsExtended() != null ? dto.getIsExtended() : false);
        entity.setExtendDate(dto.getExtendedDate());
        entity.setAdditionalDates(dto.getAdditionalDates());
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
    }

    private void updateFeesEntity(FeesEntity entity, FeesRequestDTO dto) {
        if (entity == null || dto == null) return;

        entity.setPaymentMode(dto.getPaymentMode());
        entity.setMode(dto.getMode());
        entity.setAdditionalFees(dto.getAdditionalFees());
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
    }

    private void updateAgeLimitEntity(AgeLimitEntity entity, AgeLimitRequestDTO dto) {
        if (entity == null || dto == null) return;

        entity.setMinAge(dto.getMinAge() != null ? dto.getMinAge() : 0);
        entity.setMaxAge(dto.getMaxAge() != null ? dto.getMaxAge() : 0);
        entity.setDesc(dto.getDescription());
        entity.setAdditionalLimit(dto.getAdditionalLimit());
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
    }

    private void updateVacancyEntity(VacancyEntity entity, VacancyRequestDTO dto) {
        if (entity == null || dto == null) return;

        entity.setTotalPost(dto.getTotalPost());
        entity.setNotificationNumber(dto.getNotificationNumber());
        entity.setDepartment(dto.getDepartment());
        entity.setRecruitmentBoard(dto.getRecruitmentBoard());
        entity.setDescription(dto.getDescription());
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());

        if (dto.getEligibilityCriteria() != null) {
            if (entity.getEligibilityCriteria() != null) {
                entity.getEligibilityCriteria().clear();
            }

            List<VacancyElgCriteriaEntity> newCriteria = dto.getEligibilityCriteria()
                    .stream()
                    .map(this::toEntity)
                    .collect(Collectors.toList());

            newCriteria.forEach(c -> {
                c.setVacancy(entity);
                entity.getEligibilityCriteria().add(c);
            });
        }
    }

    //    Request mapping methods
    private ImpDateEntity toEntity(ImpDateRequestDTO dto) {
        if (dto == null) return null;

        ImpDateEntity entity = new ImpDateEntity();
        entity.setStartDate(dto.getStartDate());
        entity.setLastDate(dto.getLastDate());
        entity.setIsExtended(dto.getIsExtended() != null ? dto.getIsExtended() : false);
        entity.setExtendDate(dto.getExtendedDate());
        entity.setAdditionalDates(dto.getAdditionalDates());
        entity.setIsActive(true);
        entity.setDeleted(false);
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
        entity.setCreatedBy(util.getCurrentUsername());

        return entity;
    }

    private FeesEntity toEntity(FeesRequestDTO dto) {
        if (dto == null) return null;

        FeesEntity entity = FeesEntity.builder()
                .paymentMode(dto.getPaymentMode())
                .mode(dto.getMode())
                .additionalFees(dto.getAdditionalFees())
                .isActive(true)
                .deleted(false)
                .build();
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
        entity.setCreatedBy(util.getCurrentUsername());
        return entity;
    }

    private AgeLimitEntity toEntity(AgeLimitRequestDTO dto) {
        if (dto == null) return null;

        AgeLimitEntity entity = AgeLimitEntity.builder()
                .minAge(dto.getMinAge() != null ? dto.getMinAge() : 0)
                .maxAge(dto.getMaxAge() != null ? dto.getMaxAge() : 0)
                .desc(dto.getDescription())
                .additionalLimit(dto.getAdditionalLimit())
                .isActive(true)
                .deleted(false)
                .build();
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
        entity.setCreatedBy(util.getCurrentUsername());
        return entity;
    }

    private VacancyEntity toEntity(VacancyRequestDTO dto) {
        if (dto == null) return null;

        VacancyEntity entity = new VacancyEntity();
        entity.setTotalPost(dto.getTotalPost());
        entity.setNotificationNumber(dto.getNotificationNumber());
        entity.setDepartment(dto.getDepartment());
        entity.setRecruitmentBoard(dto.getRecruitmentBoard());
        entity.setDescription(dto.getDescription());
        entity.setIsActive(true);
        entity.setDeleted(false);
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
        entity.setCreatedBy(util.getCurrentUsername());

        if (dto.getEligibilityCriteria() != null) {
            List<VacancyElgCriteriaEntity> criteria = dto.getEligibilityCriteria()
                    .stream()
                    .map(this::toEntity)
                    .collect(Collectors.toList());

            criteria.forEach(c -> {
                c.setVacancy(entity);

                c.setUpdatedAt(Instant.now());
                c.setCreatedBy(util.getCurrentUsername());
                c.setLastModifiedBy(util.getCurrentUsername());
            });
            entity.setEligibilityCriteria(criteria);
        }

        return entity;
    }

    private VacancyElgCriteriaEntity toEntity(VacancyElgCriteriaRequestDTO dto) {
        if (dto == null) return null;

        VacancyElgCriteriaEntity entity = new VacancyElgCriteriaEntity();
        entity.setPostName(dto.getPostName());
        entity.setNoOfPost(dto.getNoOfPost());
        entity.setPostCode(dto.getPostCode());
        entity.setGrade(dto.getGrade());
        entity.setPayScale(dto.getPayScale());
        entity.setEligibility(dto.getEligibility());
        entity.setSpecialRequirements(dto.getSpecialRequirements());
        entity.setRemarks(dto.getRemarks());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setIsActive(true);
        entity.setDeleted(false);
        entity.setUpdatedAt(Instant.now());
        entity.setLastModifiedBy(util.getCurrentUsername());
        entity.setCreatedBy(util.getCurrentUsername());

        return entity;
    }

    // Response mapping methods
    private ImpDateResponseDTO toResponseDTO(ImpDateEntity entity) {
        if (entity == null) return null;

        return ImpDateResponseDTO.builder()
                .id(entity.getId())
                .startDate(entity.getStartDate())
                .lastDate(entity.getLastDate())
                .isExtended(entity.getIsExtended())
                .extendDate(entity.getExtendDate())
                .additionalDates(entity.getAdditionalDates())
                .isActive(entity.getIsActive())
                .build();
    }

    private FeesResponseDTO toResponseDTO(FeesEntity entity) {
        if (entity == null) return null;

        return FeesResponseDTO.builder()
                .id(entity.getId())
                .paymentMode(entity.getPaymentMode())
                .mode(entity.getMode().toArray(new String[0]))
                .applicationFees(entity.getAdditionalFees())
                .build();
    }

    private AgeLimitResponseDTO toResponseDTO(AgeLimitEntity entity) {
        if (entity == null) return null;

        return AgeLimitResponseDTO.builder()
                .id(entity.getId().toString())
                .minAge(entity.getMinAge())
                .maxAge(entity.getMaxAge())
                .description(entity.getDesc())
                .additionalLimit(entity.getAdditionalLimit())
                .isActive(entity.getIsActive())
                .build();
    }

    private VacancyResponseDTO toResponseDTO(VacancyEntity entity) {
        if (entity == null) return null;

        List<VacancyElgCriteriaResponseDTO> criteria = null;
        if (entity.getEligibilityCriteria() != null) {
            criteria = entity.getEligibilityCriteria()
                    .stream()
                    .map(this::toResponseDTO)
                    .collect(Collectors.toList());
        }

        return VacancyResponseDTO.builder()
                .id(entity.getId())
                .totalPost(entity.getTotalPost())
                .notificationNumber(entity.getNotificationNumber())
                .department(entity.getDepartment())
                .recruitmentBoard(entity.getRecruitmentBoard())
                .description(entity.getDescription())
                .isActive(entity.getIsActive())
                .eligibilityCriteria(criteria)
                .build();
    }

    private VacancyElgCriteriaResponseDTO toResponseDTO(VacancyElgCriteriaEntity entity) {
        if (entity == null) return null;

        return VacancyElgCriteriaResponseDTO.builder()
                .id(entity.getId())
                .postName(entity.getPostName())
                .noOfPost(entity.getNoOfPost())
                .postCode(entity.getPostCode())
                .grade(entity.getGrade())
                .payScale(entity.getPayScale())
                .eligibility(entity.getEligibility())
                .specialRequirements(entity.getSpecialRequirements())
                .remarks(entity.getRemarks())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.getIsActive())
                .build();
    }
}