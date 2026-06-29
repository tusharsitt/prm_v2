package org.tushar.prm_v2server.employee.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.employee.dto.response.EmployeeResponse;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;
import org.tushar.prm_v2server.employee.mapper.EmployeeMapper;
import org.tushar.prm_v2server.employee.repository.EmployeeDetailsRepository;
import org.tushar.prm_v2server.profile.entity.UserProfile;
import org.tushar.prm_v2server.profile.repository.UserProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeDetailsRepository employeeDetailsRepository;
    private final UserProfileRepository userProfileRepository;
    private final EmployeeMapper employeeMapper;

    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        List<EmployeeDetails> employees = employeeDetailsRepository.findAll();
        Map<Long, UserProfile.Department> departmentByEmployeeId = userProfileRepository
                .findAllById(employees.stream().map(EmployeeDetails::getEmployeeId).toList())
                .stream()
                .collect(Collectors.toMap(UserProfile::getUserId, UserProfile::getDepartment));

        return employees.stream()
                .map(employee -> employeeMapper.toResponse(
                        employee, departmentByEmployeeId.get(employee.getEmployeeId())))
                .toList();
    }
}
