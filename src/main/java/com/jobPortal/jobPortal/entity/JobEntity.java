package com.jobPortal.jobPortal.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jobPortal.jobPortal.enums.ExamPattern;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Table(name = "job", indexes = {
        @Index(name = "idx_job_name", columnList = "job_name"),
        @Index(name = "idx_job_pattern", columnList = "exam_pattern"),
        @Index(name = "idx_job_active", columnList = "is_active")
})
@Data
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE job SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class JobEntity extends AuditInfo {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    @NotNull(message = "job name is required")
    @Column(name = "job_name", nullable = false, length = 500)
    private String jobName;

    @NotNull(message = "jd is required")
    @Column(name = "jd", columnDefinition = "TEXT")
    private String jobDescription;

    @Column(name = "notification_number", length = 100)
    private String notificationNumber;

    @Column(name = "department", length = 200)
    private String department;

    @Column(name = "organization", length = 200)
    private String organization;

    @Enumerated(EnumType.STRING)
    @Column(name = "exam_pattern")
    private ExamPattern examPattern;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "job_sources",
            joinColumns = @JoinColumn(name = "job_id"),
            indexes = @Index(name = "idx_job_sources_job_id", columnList = "job_id"))
    @Column(name = "source", length = 200)
    private List<String> sources = new ArrayList<>();

    // One-to-One relationships
    @OneToOne(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private ImpDateEntity impDate;

    @OneToOne(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private FeesEntity fees;

    @OneToOne(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private AgeLimitEntity ageLimit;

    @OneToOne(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private VacancyEntity vacancy;
}
