package com.jobPortal.jobPortal.repository;

import com.jobPortal.jobPortal.entity.VacancyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VacancyReopository extends JpaRepository<VacancyEntity, String> {
}
