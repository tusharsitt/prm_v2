package org.tushar.prm_v2server.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tushar.prm_v2server.profile.entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
}
