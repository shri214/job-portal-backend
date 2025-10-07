package com.jobPortal.jobPortal.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import java.util.ArrayList;
import java.util.List;

@Table(name = "vacancy_details", indexes = {
        @Index(name = "idx_vacancy_job_id", columnList = "job_id"), // Index on foreign key
        @Index(name = "idx_vacancy_active", columnList = "is_active"),
        @Index(name = "idx_vacancy_deleted", columnList = "deleted")
})
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Where(clause = "deleted=false")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class VacancyEntity extends AuditInfo {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    @Column(name = "total_post")
    private Integer totalPost;

    @Column(name = "notification_number", length = 100)
    private String notificationNumber;

    @Column(name = "department", length = 200)
    private String department;

    @Column(name = "recruitment_board", length = 200)
    private String recruitmentBoard;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    // CORRECTED: OneToMany relationship - VacancyEntity is the parent
    @OneToMany(mappedBy = "vacancy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private List<VacancyElgCriteriaEntity> eligibilityCriteria = new ArrayList<>();

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    @JsonBackReference
    @ToString.Exclude
    private JobEntity job;

    public void addEligibilityCriteria(VacancyElgCriteriaEntity criteria) {
        if (eligibilityCriteria == null) {
            eligibilityCriteria = new ArrayList<>();
        }
        eligibilityCriteria.add(criteria);
        criteria.setVacancy(this);
    }

    public void removeEligibilityCriteria(VacancyElgCriteriaEntity criteria) {
        if (eligibilityCriteria != null) {
            eligibilityCriteria.remove(criteria);
            criteria.setVacancy(null);
        }
    }
}