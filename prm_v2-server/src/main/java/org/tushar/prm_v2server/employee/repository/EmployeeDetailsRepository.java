package org.tushar.prm_v2server.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;

public interface EmployeeDetailsRepository extends JpaRepository<EmployeeDetails, Long> {
}
