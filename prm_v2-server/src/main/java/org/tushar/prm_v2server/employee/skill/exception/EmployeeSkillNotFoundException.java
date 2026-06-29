package org.tushar.prm_v2server.employee.skill.exception;

public class EmployeeSkillNotFoundException extends RuntimeException {
    public EmployeeSkillNotFoundException(Long employeeId, Long skillId) {
        super("No skill '" + skillId + "' found for employee '" + employeeId + "'");
    }
}
