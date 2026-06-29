package com.tushar.prmclient.dto.employee;

public class UpdateEmployeeSkillProficiencyRequest {

    private Proficiency proficiency;

    public UpdateEmployeeSkillProficiencyRequest() {
    }

    public UpdateEmployeeSkillProficiencyRequest(Proficiency proficiency) {
        this.proficiency = proficiency;
    }

    public Proficiency getProficiency() {
        return proficiency;
    }

    public void setProficiency(Proficiency proficiency) {
        this.proficiency = proficiency;
    }
}
