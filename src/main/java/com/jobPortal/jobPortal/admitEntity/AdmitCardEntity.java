package com.jobPortal.jobPortal.admitEntity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jobPortal.jobPortal.entity.AuditInfo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Table(name = "admit_card", indexes = {
        @Index(name = "idx_admit_card_id", columnList = "id"),
        @Index(name = "idx_admit_card_active", columnList = "is_active"),
        @Index(name = "idx_admit_card_deleted", columnList = "deleted")
})
@Entity
@Data
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE admit_card SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class AdmitCardEntity extends AuditInfo {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    @NotNull(message = "job name is required")
    @Column(name = "job_name", nullable = false, length = 500)
    private String jobName;

    @Column(name = "job_admit_name")
    private String jobAdmitName;

    @Column(name = "post_date")
    private String postDate;

    @NotNull(message = "jd is required")
    @Column(name = "jd", columnDefinition = "TEXT")
    private String jobDescription;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @OneToOne(mappedBy = "admitCardEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private AdmitCardImpDateEntity admitCardImpDateEntity;

    @OneToOne(mappedBy = "admitCardEntity", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private AdmitCardFeesEntity admitCardFeesEntity;

    @OneToOne(mappedBy = "admitCardEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private AdmitCardAgeEntity admitCardAgeEntity;

    @OneToMany(mappedBy = "admitCardEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private List<AdmitCardEleCriteriaEntity> admitCardEleCriteriaEntity=new ArrayList<>();

    @OneToOne(mappedBy = "admitCardEntity", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonManagedReference
    @ToString.Exclude
    private AdmitCardDownloadStepEntity admitCardDownloadStepEntity;
}
