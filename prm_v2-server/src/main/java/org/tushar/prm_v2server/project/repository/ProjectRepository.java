package org.tushar.prm_v2server.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.project.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}
