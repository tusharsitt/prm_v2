package org.tushar.prm_v2server.project.milestone.exception;

public class MilestoneNotFoundException extends RuntimeException {

    public MilestoneNotFoundException(Long milestoneId) {
        super("No milestone found with id '" + milestoneId + "'");
    }
}
