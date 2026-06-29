package org.tushar.prm_v2server.project.milestone.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.tushar.prm_v2server.project.milestone.dto.request.CreateMilestoneRequest;
import org.tushar.prm_v2server.project.milestone.dto.request.UpdateMilestoneStatusRequest;
import org.tushar.prm_v2server.project.milestone.dto.response.MilestoneResponse;
import org.tushar.prm_v2server.project.milestone.service.MilestoneService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MilestoneController {

    private final MilestoneService milestoneService;

    @GetMapping("/projects/{projectId}/milestones")
    @PreAuthorize("hasAuthority('VIEW_PROJECTS')")
    public ResponseEntity<List<MilestoneResponse>> getMilestonesForProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(milestoneService.getMilestonesForProject(projectId));
    }

    @PostMapping("/projects/{projectId}/milestones")
    @PreAuthorize("hasAuthority('MANAGE_MILESTONES')")
    public ResponseEntity<MilestoneResponse> addMilestone(@PathVariable Long projectId,
                                                           @Valid @RequestBody CreateMilestoneRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(milestoneService.addMilestone(projectId, request));
    }

    @PutMapping("/milestones/{id}/status")
    @PreAuthorize("hasAuthority('MANAGE_MILESTONES')")
    public ResponseEntity<MilestoneResponse> updateMilestoneStatus(@PathVariable Long id,
                                                                    @Valid @RequestBody UpdateMilestoneStatusRequest request) {
        return ResponseEntity.ok(milestoneService.updateMilestoneStatus(id, request));
    }
}
