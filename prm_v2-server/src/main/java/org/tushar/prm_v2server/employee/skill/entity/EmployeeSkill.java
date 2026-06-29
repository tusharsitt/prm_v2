package org.tushar.prm_v2server.employee.skill.entity;

import org.tushar.prm_v2server.common.entity.BaseAuditingEntity;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;
import org.tushar.prm_v2server.skill.entity.Skill;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employee_skills")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class EmployeeSkill extends BaseAuditingEntity {

    @EmbeddedId
    private EmployeeSkillId id = new EmployeeSkillId();

    @NonNull
    @MapsId("employeeId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private EmployeeDetails employee;

    @NonNull
    @MapsId("skillId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "proficiency", nullable = false)
    private Proficiency proficiency;

    public enum Proficiency {
        Noob, Beginner, Working, Intermediate, Advanced, Expert, GodLevel
    }
}
