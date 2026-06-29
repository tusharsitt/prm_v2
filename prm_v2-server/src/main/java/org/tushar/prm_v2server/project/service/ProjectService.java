package org.tushar.prm_v2server.project.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.auth.exception.UserNotFoundException;
import org.tushar.prm_v2server.auth.repository.UserRepository;
import org.tushar.prm_v2server.project.dto.request.CreateProjectRequest;
import org.tushar.prm_v2server.project.dto.request.UpdateProjectRequest;
import org.tushar.prm_v2server.project.dto.response.ProjectResponse;
import org.tushar.prm_v2server.project.entity.Project;
import org.tushar.prm_v2server.project.exception.DuplicateProjectNameException;
import org.tushar.prm_v2server.project.exception.ProjectManagerNotEligibleException;
import org.tushar.prm_v2server.project.exception.ProjectNotFoundException;
import org.tushar.prm_v2server.project.mapper.ProjectMapper;
import org.tushar.prm_v2server.project.milestone.entity.Milestone;
import org.tushar.prm_v2server.project.milestone.entity.Milestone.MilestoneStatus;
import org.tushar.prm_v2server.project.milestone.repository.MilestoneRepository;
import org.tushar.prm_v2server.project.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private static final String MANAGER_ROLE_AUTHORITY = "ROLE_Manager";
    private static final String NOT_A_MANAGER_MESSAGE = "The selected user does not hold the Manager role";

    private final ProjectRepository projectRepository;
    private final MilestoneRepository milestoneRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;

    @Transactional
    public ProjectResponse createProject(CreateProjectRequest request) {
        if (projectRepository.existsByName(request.name())) {
            throw new DuplicateProjectNameException(request.name());
        }
        User manager = requireManagerRole(request.managerId());

        Project project = new Project(request.name(), request.startDate(), request.status(),
                Project.ProjectHealth.OnTrack, manager);
        project.setDescription(request.description());
        project.setEndDate(request.endDate());

        Project savedProject = projectRepository.save(project);
        return toResponse(savedProject, manager.getFullName(), 0, 0);
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(project -> toResponse(project, project.getManager().getFullName(),
                        sumStoryPoints(project.getId(), null), sumStoryPoints(project.getId(), MilestoneStatus.Done)))
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long id) {
        Project project = findProjectOrThrow(id);
        return toResponse(project, project.getManager().getFullName(),
                sumStoryPoints(id, null), sumStoryPoints(id, MilestoneStatus.Done));
    }

    @Transactional
    public ProjectResponse updateProject(Long id, UpdateProjectRequest request) {
        Project project = findProjectOrThrow(id);
        if (projectRepository.existsByNameAndIdNot(request.name(), id)) {
            throw new DuplicateProjectNameException(request.name());
        }
        User manager = requireManagerRole(request.managerId());

        project.setName(request.name());
        project.setDescription(request.description());
        project.setStartDate(request.startDate());
        project.setEndDate(request.endDate());
        project.setStatus(request.status());
        project.setManager(manager);

        Project savedProject = projectRepository.save(project);
        return toResponse(savedProject, manager.getFullName(),
                sumStoryPoints(id, null), sumStoryPoints(id, MilestoneStatus.Done));
    }

    private Project findProjectOrThrow(Long id) {
        return projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    private User requireManagerRole(Long managerId) {
        User manager = userRepository.findById(managerId)
                .orElseThrow(() -> new UserNotFoundException(managerId));
        boolean hasManagerRole = manager.getAuthorities().stream()
                .anyMatch(authority -> MANAGER_ROLE_AUTHORITY.equals(authority.getAuthority()));
        if (!hasManagerRole) {
            throw new ProjectManagerNotEligibleException(NOT_A_MANAGER_MESSAGE);
        }
        return manager;
    }

    private Integer sumStoryPoints(Long projectId, MilestoneStatus statusFilter) {
        List<Milestone> milestones = milestoneRepository.findByProjectIdOrderById(projectId);
        return milestones.stream()
                .filter(milestone -> statusFilter == null || milestone.getStatus() == statusFilter)
                .map(Milestone::getStoryPoint)
                .filter(storyPoint -> storyPoint != null)
                .mapToInt(Integer::intValue)
                .sum();
    }

    private ProjectResponse toResponse(Project project, String managerName, Integer totalStoryPoints,
                                        Integer completedStoryPoints) {
        return projectMapper.toResponse(project, managerName, totalStoryPoints, completedStoryPoints);
    }
}
