package org.tushar.prm_v2server.auth.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long userId) {
        super("No user found with id '" + userId + "'");
    }
}
