package org.tushar.prm_v2server.profile.exception;

public class UserProfileNotFoundException extends RuntimeException {
    public UserProfileNotFoundException(Long userId) {
        super("No profile found for user id '" + userId + "'");
    }
}
