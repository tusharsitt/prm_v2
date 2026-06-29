package com.tushar.prmclient.api.employee;

import java.util.Arrays;
import java.util.List;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.employee.AddEmployeeSkillRequest;
import com.tushar.prmclient.dto.employee.AssignManagerRequest;
import com.tushar.prmclient.dto.employee.EmployeeResponse;
import com.tushar.prmclient.dto.employee.EmployeeSkillResponse;
import com.tushar.prmclient.dto.employee.SkillResponse;
import com.tushar.prmclient.dto.employee.UpdateEmployeeSkillProficiencyRequest;

public class EmployeeApiService {

    private static final String EMPLOYEES_PATH = "/employees";
    private static final String SKILLS_PATH = "/skills";
    private static final String EMPLOYEE_SKILLS_PATH = "/employeeSkills";
    private static final String USER_PROFILE_PATH = "/userProfile";
    private static final String PROFICIENCY_SEGMENT = "/proficiency";
    private static final String MANAGER_ID_SEGMENT = "/managerId";

    private final AppContext context;

    public EmployeeApiService(AppContext context) {
        this.context = context;
    }

    public List<EmployeeResponse> getAllEmployees() {
        EmployeeResponse[] employees = context.getApiClient().get(EMPLOYEES_PATH, EmployeeResponse[].class);
        return Arrays.asList(employees);
    }

    public List<EmployeeSkillResponse> getSkillsForEmployee(Long employeeId) {
        EmployeeSkillResponse[] skills = context.getApiClient()
                .get(EMPLOYEES_PATH + "/" + employeeId + SKILLS_PATH, EmployeeSkillResponse[].class);
        return Arrays.asList(skills);
    }

    public EmployeeSkillResponse addSkill(Long employeeId, AddEmployeeSkillRequest request) {
        return context.getApiClient().post(
                EMPLOYEES_PATH + "/" + employeeId + SKILLS_PATH, request, EmployeeSkillResponse.class);
    }

    public EmployeeSkillResponse updateSkillProficiency(Long employeeId, Long skillId,
                                                          UpdateEmployeeSkillProficiencyRequest request) {
        return context.getApiClient().put(
                EMPLOYEE_SKILLS_PATH + "/" + employeeId + "/" + skillId + PROFICIENCY_SEGMENT,
                request, EmployeeSkillResponse.class);
    }

    public void removeSkill(Long employeeId, Long skillId) {
        context.getApiClient().delete(EMPLOYEE_SKILLS_PATH + "/" + employeeId + "/" + skillId);
    }

    public List<SkillResponse> getAllSkills() {
        SkillResponse[] skills = context.getApiClient().get(SKILLS_PATH, SkillResponse[].class);
        return Arrays.asList(skills);
    }

    public void assignManager(Long employeeId, Long managerId) {
        context.getApiClient().put(
                USER_PROFILE_PATH + "/" + employeeId + MANAGER_ID_SEGMENT,
                new AssignManagerRequest(managerId), Void.class);
    }
}
