package org.tushar.prm_v2server.auth.event;

import org.springframework.context.ApplicationEvent;
import org.tushar.prm_v2server.auth.entity.Role;
import org.tushar.prm_v2server.auth.entity.User;
import org.tushar.prm_v2server.profile.entity.UserProfile;

public class UserRegisteredEvent extends ApplicationEvent {

    private final User user;
    private final Role role;
    private final UserProfile.Department department;

    public UserRegisteredEvent(Object source, User user, Role role, UserProfile.Department department) {
        super(source);
        this.user = user;
        this.role = role;
        this.department = department;
    }

    public User getUser() {
        return user;
    }

    public Role getRole() {
        return role;
    }

    public UserProfile.Department getDepartment() {
        return department;
    }
}
