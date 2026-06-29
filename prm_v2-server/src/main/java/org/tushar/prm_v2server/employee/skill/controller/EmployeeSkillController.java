package org.tushar.prm_v2server.employee.skill.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.tushar.prm_v2server.employee.skill.dto.request.AddEmployeeSkillRequest;
import org.tushar.prm_v2server.employee.skill.dto.request.UpdateEmployeeSkillProficiencyRequest;
import org.tushar.prm_v2server.employee.skill.dto.response.EmployeeSkillResponse;
import org.tushar.prm_v2server.employee.skill.service.EmployeeSkillService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('MANAGE_EMPLOYEE_SKILLS')")
public class EmployeeSkillController {

    private final EmployeeSkillService employeeSkillService;

    @GetMapping("/employees/{employeeId}/skills")
    public ResponseEntity<List<EmployeeSkillResponse>> getSkillsForEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeSkillService.getSkillsForEmployee(employeeId));
    }

    @PostMapping("/employees/{employeeId}/skills")
    public ResponseEntity<EmployeeSkillResponse> addSkill(@PathVariable Long employeeId,
                                                           @Valid @RequestBody AddEmployeeSkillRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeSkillService.addSkill(employeeId, request));
    }

    @PutMapping("/employeeSkills/{employeeId}/{skillId}/proficiency")
    public ResponseEntity<EmployeeSkillResponse> updateProficiency(
            @PathVariable Long employeeId, @PathVariable Long skillId,
            @Valid @RequestBody UpdateEmployeeSkillProficiencyRequest request) {
        return ResponseEntity.ok(employeeSkillService.updateProficiency(employeeId, skillId, request));
    }

    @DeleteMapping("/employeeSkills/{employeeId}/{skillId}")
    public ResponseEntity<Void> removeSkill(@PathVariable Long employeeId, @PathVariable Long skillId) {
        employeeSkillService.removeSkill(employeeId, skillId);
        return ResponseEntity.noContent().build();
    }
}
