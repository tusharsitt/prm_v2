package org.tushar.prm_v2server.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.auth.entity.UserRole;
import org.tushar.prm_v2server.auth.entity.UserRoleId;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}
