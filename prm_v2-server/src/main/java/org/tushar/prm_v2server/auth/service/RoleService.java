package org.tushar.prm_v2server.auth.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.tushar.prm_v2server.auth.dto.response.RoleResponse;
import org.tushar.prm_v2server.auth.mapper.RoleMapper;
import org.tushar.prm_v2server.auth.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(roleMapper::toResponse)
                .toList();
    }
}
