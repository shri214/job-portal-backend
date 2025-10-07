package com.jobPortal.jobPortal.repository;

import com.jobPortal.jobPortal.entity.VacancyElgCriteriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VcancyElgCriteriaRepository extends JpaRepository<VacancyElgCriteriaEntity, String> {
    @Query("SELECT v FROM VacancyElgCriteriaEntity v WHERE v.vacancy.id = :vacancyId AND v.isActive = true AND v.deleted = false ORDER BY v.displayOrder")
    List<VacancyElgCriteriaEntity> findByVacancyIdOrderByDisplayOrder(@Param("vacancyId") String vacancyId);

    @Query("SELECT SUM(v.noOfPost) FROM VacancyElgCriteriaEntity v WHERE v.vacancy.id = :vacancyId AND v.isActive = true AND v.deleted = false")
    Integer getTotalPostsByVacancyId(@Param("vacancyId") String vacancyId);
}
