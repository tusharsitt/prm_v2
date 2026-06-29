package com.tushar.prmclient.dto.project;

public class UpdateMilestoneStatusRequest {

    private MilestoneStatus status;

    public UpdateMilestoneStatusRequest() {
    }

    public UpdateMilestoneStatusRequest(MilestoneStatus status) {
        this.status = status;
    }

    public MilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(MilestoneStatus status) {
        this.status = status;
    }
}
