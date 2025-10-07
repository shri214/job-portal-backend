package com.jobPortal.jobPortal.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Table(name = "age_limit", indexes = {
        @Index(name = "idx_age_limit_job_id", columnList = "job_id"), // Index on foreign key
        @Index(name = "idx_age_limit_active", columnList = "is_active"),
        @Index(name = "idx_age_limit_deleted", columnList = "deleted")
})
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@SQLDelete(sql = "UPDATE application_fees SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class AgeLimitEntity extends AuditInfo {

    @Id
    @GeneratedValue
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "min_age")
    private Integer minAge;

    @Column(name = "max_age")
    private Integer maxAge;

    @Column(name = "description")
    private String desc;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "additional_limit", columnDefinition = "json")
    private Map<String, Object> additionalLimit = new HashMap<>();

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    @JsonBackReference
    @ToString.Exclude
    private JobEntity job;

    public Object getAdditionalLimit(String key) {
        return additionalLimit != null ? additionalLimit.get(key) : null;
    }

    public void setAdditionalLimit(String key, Object value) {
        if (additionalLimit == null) {
            additionalLimit = new HashMap<>();
        }
        additionalLimit.put(key, value);
    }
}
