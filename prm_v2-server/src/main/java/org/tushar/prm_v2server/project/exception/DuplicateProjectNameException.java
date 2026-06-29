package org.tushar.prm_v2server.project.exception;

public class DuplicateProjectNameException extends RuntimeException {

    public DuplicateProjectNameException(String name) {
        super("Project name '" + name + "' is already taken");
    }
}
