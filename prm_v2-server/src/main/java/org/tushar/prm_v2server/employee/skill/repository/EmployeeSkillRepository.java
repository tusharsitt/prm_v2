package org.tushar.prm_v2server.employee.skill.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkill;
import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkillId;

public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill, EmployeeSkillId> {

    List<EmployeeSkill> findByEmployee_EmployeeId(Long employeeId);
}
