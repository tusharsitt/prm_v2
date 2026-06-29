package org.tushar.prm_v2server.project.milestone.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.project.entity.Project;
import org.tushar.prm_v2server.project.entity.Project.ProjectStatus;
import org.tushar.prm_v2server.project.exception.ProjectNotFoundException;
import org.tushar.prm_v2server.project.milestone.dto.request.CreateMilestoneRequest;
import org.tushar.prm_v2server.project.milestone.dto.request.UpdateMilestoneStatusRequest;
import org.tushar.prm_v2server.project.milestone.dto.response.MilestoneResponse;
import org.tushar.prm_v2server.project.milestone.entity.Milestone;
import org.tushar.prm_v2server.project.milestone.entity.Milestone.MilestoneStatus;
import org.tushar.prm_v2server.project.milestone.exception.MilestoneCreationNotAllowedException;
import org.tushar.prm_v2server.project.milestone.exception.MilestoneNotFoundException;
import org.tushar.prm_v2server.project.milestone.mapper.MilestoneMapper;
import org.tushar.prm_v2server.project.milestone.repository.MilestoneRepository;
import org.tushar.prm_v2server.project.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MilestoneService {

    private static final String PROJECT_COMPLETED_MESSAGE =
            "Cannot add a milestone to a project that is already Completed";

    private final MilestoneRepository milestoneRepository;
    private final ProjectRepository projectRepository;
    private final MilestoneMapper milestoneMapper;

    @Transactional(readOnly = true)
    public List<MilestoneResponse> getMilestonesForProject(Long projectId) {
        requireProjectExists(projectId);
        return milestoneRepository.findByProjectIdOrderById(projectId).stream()
                .map(milestoneMapper::toResponse)
                .toList();
    }

    @Transactional
    public MilestoneResponse addMilestone(Long projectId, CreateMilestoneRequest request) {
        Project project = requireProjectExists(projectId);
        if (project.getStatus() == ProjectStatus.Completed) {
            throw new MilestoneCreationNotAllowedException(PROJECT_COMPLETED_MESSAGE);
        }

        Milestone milestone = new Milestone(project, request.name(), MilestoneStatus.NotStarted);
        milestone.setDueDate(request.dueDate());
        milestone.setStoryPoint(request.storyPoint());

        Milestone savedMilestone = milestoneRepository.save(milestone);
        return milestoneMapper.toResponse(savedMilestone);
    }

    @Transactional
    public MilestoneResponse updateMilestoneStatus(Long milestoneId, UpdateMilestoneStatusRequest request) {
        Milestone milestone = milestoneRepository.findById(milestoneId)
                .orElseThrow(() -> new MilestoneNotFoundException(milestoneId));
        milestone.setStatus(request.status());

        Milestone savedMilestone = milestoneRepository.save(milestone);
        return milestoneMapper.toResponse(savedMilestone);
    }

    private Project requireProjectExists(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(projectId));
    }
}
