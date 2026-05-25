package com.saas.multitenant.dto;

import jakarta.validation.constraints.NotBlank;

public class ProjectRequest {

    @NotBlank
    private String projectName;

    private String description;

    public String getProjectName() {
        return projectName;
    }

    public String getDescription() {
        return description;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}