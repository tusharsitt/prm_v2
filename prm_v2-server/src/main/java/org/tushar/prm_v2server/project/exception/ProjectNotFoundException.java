package org.tushar.prm_v2server.project.exception;

public class ProjectNotFoundException extends RuntimeException {

    public ProjectNotFoundException(Long projectId) {
        super("No project found with id '" + projectId + "'");
    }
}
