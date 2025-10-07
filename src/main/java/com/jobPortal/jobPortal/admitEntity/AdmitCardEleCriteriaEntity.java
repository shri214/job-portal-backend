package com.jobPortal.jobPortal.admitEntity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jobPortal.jobPortal.entity.AuditInfo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SQLUpdate;
import org.hibernate.annotations.Where;

@Table(name = "admit_card_ele_criteria")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@SQLUpdate(sql = "UPDATE admit_card_ele_criteria SET deleted = true WHERE id =?")
@Where(clause = "deleted=false")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@EqualsAndHashCode(callSuper = true)
public class AdmitCardEleCriteriaEntity extends AuditInfo {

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

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "eligibility", columnDefinition = "TEXT")
    private String eligibility;

    @Column(name = "special_requirements", columnDefinition = "TEXT")
    private String specialRequirements;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admit_card_id")
    @JsonBackReference
    @ToString.Exclude
    private AdmitCardEntity admitCardEntity;
}
