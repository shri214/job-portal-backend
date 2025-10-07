package com.jobPortal.jobPortal.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;


@Table(name = "vacancy_elg_criteria", indexes = {
        @Index(name = "idx_elg_vacancy_id", columnList = "vacancy_id"), // Index on foreign key
        @Index(name = "idx_elg_post_name", columnList = "post_name"),
        @Index(name = "idx_elg_active", columnList = "is_active")
})
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Where(clause = "deleted=false")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class VacancyElgCriteriaEntity extends AuditInfo {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    @NotBlank(message = "post name is required")
    @Column(name = "post_name", length = 200)
    private String postName;

    @NotNull(message = "number of post is required")
    @Column(name = "no_of_post")
    private Integer noOfPost; 

    @Column(name = "post_code", length = 50)
    private String postCode;

    @Column(name = "grade", length = 50)
    private String grade;

    @Column(name = "pay_scale", length = 100)
    private String payScale;

    @Column(name = "eligibility", columnDefinition = "TEXT")
    private String eligibility;

    @Column(name = "special_requirements", columnDefinition = "TEXT")
    private String specialRequirements;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "display_order")
    private Integer displayOrder; // For ordering posts in UI

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacancy_id")
    @JsonBackReference
    @ToString.Exclude
    private VacancyEntity vacancy;
}
