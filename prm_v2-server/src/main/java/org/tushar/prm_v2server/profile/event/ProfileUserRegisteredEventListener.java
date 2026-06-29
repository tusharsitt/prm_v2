package org.tushar.prm_v2server.profile.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.tushar.prm_v2server.auth.event.UserRegisteredEvent;
import org.tushar.prm_v2server.profile.entity.UserProfile;
import org.tushar.prm_v2server.profile.repository.UserProfileRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProfileUserRegisteredEventListener {

    private final UserProfileRepository userProfileRepository;

    @EventListener
    public void onUserRegistered(UserRegisteredEvent event) {
        UserProfile userProfile = new UserProfile(event.getUser(), event.getDepartment());
        userProfileRepository.save(userProfile);
    }
}
