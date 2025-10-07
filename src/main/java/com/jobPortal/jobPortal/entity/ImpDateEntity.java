package com.jobPortal.jobPortal.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.type.SqlTypes;

import java.util.HashMap;
import java.util.Map;


@Table(name = "imp_date", indexes = {
        @Index(name = "idx_imp_date_job_id", columnList = "job_id"), // Index on foreign key
        @Index(name = "idx_imp_date_active", columnList = "is_active"),
        @Index(name = "idx_imp_date_deleted", columnList = "deleted")
})
@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE application_fees SET deleted = true WHERE id = ?")
@Where(clause = "deleted=false")
public class ImpDateEntity extends AuditInfo {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    // Basic Application Dates
    @Column(name = "start_date")
    private String startDate;

    @Column(name = "last_date")
    private String lastDate;

    //extension
    @Column(name = "is_extended", nullable = false)
    private Boolean isExtended = false;

    @Column(name = "extended_date")
    private String extendDate;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "additional_dates", columnDefinition = "json")
    private Map<String, Object> additionalDates = new HashMap<>();

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    @JsonBackReference
    @ToString.Exclude
    private JobEntity job;

    public Object getAdditionalDate(String key) {
        return additionalDates != null ? additionalDates.get(key) : null;
    }

    public void setAdditionalDate(String key, Object value) {
        if (additionalDates == null) {
            additionalDates = new HashMap<>();
        }
        additionalDates.put(key, value);
    }

}
