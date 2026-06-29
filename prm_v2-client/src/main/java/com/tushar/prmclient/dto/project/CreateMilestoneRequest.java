package com.tushar.prmclient.dto.project;

public class CreateMilestoneRequest {

    private String name;
    private String dueDate;
    private Integer storyPoint;

    public CreateMilestoneRequest() {
    }

    public CreateMilestoneRequest(String name, String dueDate, Integer storyPoint) {
        this.name = name;
        this.dueDate = dueDate;
        this.storyPoint = storyPoint;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public Integer getStoryPoint() {
        return storyPoint;
    }

    public void setStoryPoint(Integer storyPoint) {
        this.storyPoint = storyPoint;
    }
}
