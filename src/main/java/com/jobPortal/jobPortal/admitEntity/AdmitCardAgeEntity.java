package com.jobPortal.jobPortal.admitEntity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jobPortal.jobPortal.entity.AuditInfo;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@EqualsAndHashCode(callSuper = true)
@Table(name = "admit_card_age", indexes = {
        @Index(name = "idx_admit_card_age_card_id", columnList = "admit_card_id"),
        @Index(name = "idx_admit_card_age_active", columnList = "is_active"),
        @Index(name = "idx_admit_card_age_deleted", columnList = "deleted")
})@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@SQLDelete(sql = "UPDATE admit_card_age SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class AdmitCardAgeEntity extends AuditInfo {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    @Column(name = "minimum_age")
    private String minimumAge;

    @Column(name = "maximum_age")
    private String maximumAge;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "total_post")
    private Integer totalPost;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admit_card_id")
    @JsonBackReference
    @ToString.Exclude
    private AdmitCardEntity admitCardEntity;

}
