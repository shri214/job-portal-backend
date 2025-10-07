package com.jobPortal.jobPortal.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Table(name = "application_fees", indexes = {
        @Index(name = "idx_application_fees_job_id", columnList = "job_id"), // Index on foreign key
        @Index(name = "idx_application_fees_active", columnList = "is_active"),
        @Index(name = "idx_application_fees_deleted", columnList = "deleted")
})
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@SQLDelete(sql = "UPDATE application_fees SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class FeesEntity extends AuditInfo {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false, nullable = false)
    private String id;

    @Column(name = "payment_mode")
    private String paymentMode;

    @Column(name = "mode")
    private List<String> mode=new ArrayList<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "application_fees", columnDefinition = "json")
    private Map<String, Object> additionalFees = new HashMap<>();

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    @JsonBackReference
    @ToString.Exclude
    private JobEntity job;

    public Object getAdditionalFee(String key) {
        return additionalFees != null ? additionalFees.get(key) : null;
    }

    public void setAdditionalFee(String key, Object value) {
        if (additionalFees == null) {
            additionalFees = new HashMap<>();
        }
        additionalFees.put(key, value);
    }
}
