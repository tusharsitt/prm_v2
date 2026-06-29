package org.tushar.prm_v2server.timesheet.entity;

import java.time.LocalDate;

import org.tushar.prm_v2server.common.entity.BaseAuditingEntity;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "timesheets", uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id", "week_start_date"}))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Timesheet extends BaseAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "timesheets_seq")
    @SequenceGenerator(name = "timesheets_seq", sequenceName = "timesheets_seq", allocationSize = 1)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private EmployeeDetails employee;

    @NonNull
    @Column(name = "week_start_date", nullable = false)
    private LocalDate weekStartDate;

    @Column(name = "submitted_date")
    private LocalDate submittedDate;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TimesheetStatus status;

    public enum TimesheetStatus {
        Pending, Submitted, Missed
    }
}
