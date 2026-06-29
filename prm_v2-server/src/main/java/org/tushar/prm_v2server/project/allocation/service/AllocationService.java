package org.tushar.prm_v2server.project.allocation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tushar.prm_v2server.project.allocation.dto.response.AllocationResponse;
import org.tushar.prm_v2server.project.allocation.mapper.AllocationMapper;
import org.tushar.prm_v2server.project.allocation.repository.AllocationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AllocationService {

    private final AllocationRepository allocationRepository;
    private final AllocationMapper allocationMapper;

    @Transactional(readOnly = true)
    public List<AllocationResponse> getAllAllocations() {
        return allocationRepository.findAllByOrderById().stream()
                .map(allocationMapper::toResponse)
                .toList();
    }
}
