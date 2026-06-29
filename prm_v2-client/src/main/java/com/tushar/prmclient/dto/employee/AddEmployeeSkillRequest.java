package com.tushar.prmclient.dto.employee;

public class AddEmployeeSkillRequest {

    private Long skillId;
    private Proficiency proficiency;

    public AddEmployeeSkillRequest() {
    }

    public AddEmployeeSkillRequest(Long skillId, Proficiency proficiency) {
        this.skillId = skillId;
        this.proficiency = proficiency;
    }

    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public Proficiency getProficiency() {
        return proficiency;
    }

    public void setProficiency(Proficiency proficiency) {
        this.proficiency = proficiency;
    }
}
