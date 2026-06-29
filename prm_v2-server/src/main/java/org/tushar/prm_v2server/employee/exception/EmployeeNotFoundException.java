package org.tushar.prm_v2server.employee.exception;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(Long employeeId) {
        super("No employee found with id '" + employeeId + "'");
    }
}
