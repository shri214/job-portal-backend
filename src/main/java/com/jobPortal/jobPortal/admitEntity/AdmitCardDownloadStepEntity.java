package com.jobPortal.jobPortal.admitEntity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jobPortal.jobPortal.entity.AuditInfo;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.type.SqlTypes;

import java.util.HashMap;
import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Table(name = "admit_card_download_step")
@Entity
@Data
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE admit_card_download_step SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class AdmitCardDownloadStepEntity extends AuditInfo {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "additional_step", columnDefinition = "json")
    private Map<String, Object> additionalStep=new HashMap<>();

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
