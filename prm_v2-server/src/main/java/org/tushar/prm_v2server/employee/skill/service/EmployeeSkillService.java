package org.tushar.prm_v2server.employee.skill.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.employee.entity.EmployeeDetails;
import org.tushar.prm_v2server.employee.exception.EmployeeNotFoundException;
import org.tushar.prm_v2server.employee.repository.EmployeeDetailsRepository;
import org.tushar.prm_v2server.employee.skill.dto.request.AddEmployeeSkillRequest;
import org.tushar.prm_v2server.employee.skill.dto.request.UpdateEmployeeSkillProficiencyRequest;
import org.tushar.prm_v2server.employee.skill.dto.response.EmployeeSkillResponse;
import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkill;
import org.tushar.prm_v2server.employee.skill.entity.EmployeeSkillId;
import org.tushar.prm_v2server.employee.skill.exception.DuplicateEmployeeSkillException;
import org.tushar.prm_v2server.employee.skill.exception.EmployeeSkillNotFoundException;
import org.tushar.prm_v2server.employee.skill.mapper.EmployeeSkillMapper;
import org.tushar.prm_v2server.employee.skill.repository.EmployeeSkillRepository;
import org.tushar.prm_v2server.skill.entity.Skill;
import org.tushar.prm_v2server.skill.exception.SkillNotFoundException;
import org.tushar.prm_v2server.skill.repository.SkillRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeSkillService {

    private final EmployeeDetailsRepository employeeDetailsRepository;
    private final SkillRepository skillRepository;
    private final EmployeeSkillRepository employeeSkillRepository;
    private final EmployeeSkillMapper employeeSkillMapper;

    @Transactional(readOnly = true)
    public List<EmployeeSkillResponse> getSkillsForEmployee(Long employeeId) {
        requireEmployee(employeeId);
        return employeeSkillRepository.findByEmployee_EmployeeId(employeeId).stream()
                .map(employeeSkillMapper::toResponse)
                .toList();
    }

    @Transactional
    public EmployeeSkillResponse addSkill(Long employeeId, AddEmployeeSkillRequest request) {
        EmployeeDetails employee = requireEmployee(employeeId);
        Skill skill = skillRepository.findById(request.skillId())
                .orElseThrow(() -> new SkillNotFoundException(request.skillId()));

        EmployeeSkillId employeeSkillId = new EmployeeSkillId(employeeId, request.skillId());
        if (employeeSkillRepository.existsById(employeeSkillId)) {
            throw new DuplicateEmployeeSkillException(employeeId, request.skillId());
        }

        EmployeeSkill employeeSkill = new EmployeeSkill(employee, skill, request.proficiency());
        employeeSkillRepository.save(employeeSkill);
        return employeeSkillMapper.toResponse(employeeSkill);
    }

    @Transactional
    public EmployeeSkillResponse updateProficiency(Long employeeId, Long skillId,
                                                     UpdateEmployeeSkillProficiencyRequest request) {
        EmployeeSkill employeeSkill = requireEmployeeSkill(employeeId, skillId);
        employeeSkill.setProficiency(request.proficiency());
        employeeSkillRepository.save(employeeSkill);
        return employeeSkillMapper.toResponse(employeeSkill);
    }

    @Transactional
    public void removeSkill(Long employeeId, Long skillId) {
        EmployeeSkill employeeSkill = requireEmployeeSkill(employeeId, skillId);
        employeeSkillRepository.delete(employeeSkill);
    }

    private EmployeeDetails requireEmployee(Long employeeId) {
        return employeeDetailsRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException(employeeId));
    }

    private EmployeeSkill requireEmployeeSkill(Long employeeId, Long skillId) {
        return employeeSkillRepository.findById(new EmployeeSkillId(employeeId, skillId))
                .orElseThrow(() -> new EmployeeSkillNotFoundException(employeeId, skillId));
    }
}
