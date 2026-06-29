package com.tushar.prmclient.api.project;

import java.util.Arrays;
import java.util.List;

import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.dto.project.AllocationResponse;
import com.tushar.prmclient.dto.project.CreateMilestoneRequest;
import com.tushar.prmclient.dto.project.CreateProjectRequest;
import com.tushar.prmclient.dto.project.MilestoneResponse;
import com.tushar.prmclient.dto.project.ProjectResponse;
import com.tushar.prmclient.dto.project.UpdateMilestoneStatusRequest;
import com.tushar.prmclient.dto.project.UpdateProjectRequest;

public class ProjectApiService {

    private static final String PROJECTS_PATH = "/projects";
    private static final String MILESTONES_SEGMENT = "/milestones";
    private static final String STATUS_SEGMENT = "/status";
    private static final String ALLOCATIONS_PATH = "/allocations";

    private final AppContext context;

    public ProjectApiService(AppContext context) {
        this.context = context;
    }

    public ProjectResponse createProject(CreateProjectRequest request) {
        return context.getApiClient().post(PROJECTS_PATH, request, ProjectResponse.class);
    }

    public List<ProjectResponse> getAllProjects() {
        ProjectResponse[] projects = context.getApiClient().get(PROJECTS_PATH, ProjectResponse[].class);
        return Arrays.asList(projects);
    }

    public ProjectResponse getProjectById(Long projectId) {
        return context.getApiClient().get(PROJECTS_PATH + "/" + projectId, ProjectResponse.class);
    }

    public ProjectResponse updateProject(Long projectId, UpdateProjectRequest request) {
        return context.getApiClient().put(PROJECTS_PATH + "/" + projectId, request, ProjectResponse.class);
    }

    public List<MilestoneResponse> getMilestonesForProject(Long projectId) {
        MilestoneResponse[] milestones = context.getApiClient()
                .get(PROJECTS_PATH + "/" + projectId + MILESTONES_SEGMENT, MilestoneResponse[].class);
        return Arrays.asList(milestones);
    }

    public MilestoneResponse addMilestone(Long projectId, CreateMilestoneRequest request) {
        return context.getApiClient().post(
                PROJECTS_PATH + "/" + projectId + MILESTONES_SEGMENT, request, MilestoneResponse.class);
    }

    public MilestoneResponse updateMilestoneStatus(Long milestoneId, UpdateMilestoneStatusRequest request) {
        return context.getApiClient().put(
                MILESTONES_SEGMENT + "/" + milestoneId + STATUS_SEGMENT, request, MilestoneResponse.class);
    }

    public List<AllocationResponse> getAllAllocations() {
        AllocationResponse[] allocations = context.getApiClient().get(ALLOCATIONS_PATH, AllocationResponse[].class);
        return Arrays.asList(allocations);
    }
}
