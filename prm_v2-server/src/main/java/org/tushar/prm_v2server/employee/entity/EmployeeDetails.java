package org.tushar.prm_v2server.employee.entity;

import java.time.LocalDate;

import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.common.entity.BaseAuditingEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employee_details")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class EmployeeDetails extends BaseAuditingEntity {

    @Id
    @Column(name = "employee_id")
    private Long employeeId;

    @NonNull
    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private User user;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private EmployeeStatus status;

    @NonNull
    @Column(name = "employment_start_date", nullable = false)
    private LocalDate employmentStartDate;

    @Column(name = "employment_end_date")
    private LocalDate employmentEndDate;

    @NonNull
    @Column(name = "is_current_employee", nullable = false)
    private Boolean isCurrentEmployee;

    public enum EmployeeStatus {
        Allocated, Bench
    }
}
