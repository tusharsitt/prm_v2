package com.tushar.prmclient.dto.employee;

public class AssignManagerRequest {

    private Long managerId;

    public AssignManagerRequest() {
    }

    public AssignManagerRequest(Long managerId) {
        this.managerId = managerId;
    }

    public Long getManagerId() {
        return managerId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }
}
