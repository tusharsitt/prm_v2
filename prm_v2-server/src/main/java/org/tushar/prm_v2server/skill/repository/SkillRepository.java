package org.tushar.prm_v2server.skill.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.skill.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {
}
