package org.tushar.prm_v2server.employee.event;

import java.time.LocalDate;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.tushar.prm_v2server.auth.event.UserRegisteredEvent;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;
import org.tushar.prm_v2server.employee.repository.EmployeeDetailsRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmployeeUserRegisteredEventListener {

    private static final String EMPLOYEE_ROLE_NAME = "Employee";

    private final EmployeeDetailsRepository employeeDetailsRepository;

    @EventListener
    public void onUserRegistered(UserRegisteredEvent event) {
        if (!EMPLOYEE_ROLE_NAME.equals(event.getRole().getName())) {
            return;
        }

        EmployeeDetails employeeDetails = new EmployeeDetails(
                event.getUser(), EmployeeDetails.EmployeeStatus.Bench, LocalDate.now(), true);
        employeeDetailsRepository.save(employeeDetails);
    }
}
