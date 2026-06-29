package org.tushar.prm_v2server.project.allocation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.project.allocation.entity.Allocation;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

    List<Allocation> findAllByOrderById();
}
