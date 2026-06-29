package org.tushar.prm_v2server.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.tushar.prm_v2server.auth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT DISTINCT u FROM User u "
            + "LEFT JOIN FETCH u.userRoles ur "
            + "LEFT JOIN FETCH ur.role r "
            + "LEFT JOIN FETCH r.permissions "
            + "WHERE u.username = :username")
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
