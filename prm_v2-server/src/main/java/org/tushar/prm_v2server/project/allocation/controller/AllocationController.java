package org.tushar.prm_v2server.project.allocation.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.tushar.prm_v2server.project.allocation.dto.response.AllocationResponse;
import org.tushar.prm_v2server.project.allocation.service.AllocationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/allocations")
@RequiredArgsConstructor
public class AllocationController {

    private final AllocationService allocationService;

    @GetMapping
    @PreAuthorize("hasAuthority('VIEW_ALLOCATIONS')")
    public ResponseEntity<List<AllocationResponse>> getAllAllocations() {
        return ResponseEntity.ok(allocationService.getAllAllocations());
    }
}
