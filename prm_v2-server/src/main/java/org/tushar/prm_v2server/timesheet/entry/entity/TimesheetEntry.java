package org.tushar.prm_v2server.timesheet.entry.entity;

import java.math.BigDecimal;

import org.tushar.prm_v2server.common.entity.BaseAuditingEntity;
import org.tushar.prm_v2server.project.entity.Project;
import org.tushar.prm_v2server.timesheet.entity.Timesheet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "timesheet_entries", uniqueConstraints = @UniqueConstraint(columnNames = {"timesheet_id", "project_id"}))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class TimesheetEntry extends BaseAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "timesheet_entries_seq")
    @SequenceGenerator(name = "timesheet_entries_seq", sequenceName = "timesheet_entries_seq", allocationSize = 1)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "timesheet_id", nullable = false)
    private Timesheet timesheet;

    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @NonNull
    @Column(name = "hours_worked", nullable = false, precision = 5, scale = 2)
    private BigDecimal hoursWorked;

    @Column(name = "activity_tag")
    private String activityTag;
}
