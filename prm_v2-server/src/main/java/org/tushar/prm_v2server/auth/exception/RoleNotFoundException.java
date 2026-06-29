package org.tushar.prm_v2server.auth.exception;

public class RoleNotFoundException extends RuntimeException {

    public RoleNotFoundException(Long roleId) {
        super("Role with id '" + roleId + "' was not found");
    }
}
