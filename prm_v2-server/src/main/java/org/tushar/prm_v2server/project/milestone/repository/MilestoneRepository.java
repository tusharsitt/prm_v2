package org.tushar.prm_v2server.project.milestone.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.project.milestone.entity.Milestone;

public interface MilestoneRepository extends JpaRepository<Milestone, Long> {

    List<Milestone> findByProjectIdOrderById(Long projectId);
}
