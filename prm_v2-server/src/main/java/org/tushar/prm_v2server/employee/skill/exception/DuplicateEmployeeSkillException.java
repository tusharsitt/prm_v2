package org.tushar.prm_v2server.employee.skill.exception;

public class DuplicateEmployeeSkillException extends RuntimeException {
    public DuplicateEmployeeSkillException(Long employeeId, Long skillId) {
        super("Employee '" + employeeId + "' already has skill '" + skillId + "' assigned");
    }
}
