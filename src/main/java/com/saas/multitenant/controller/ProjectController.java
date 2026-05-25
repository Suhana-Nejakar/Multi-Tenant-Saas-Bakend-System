package com.saas.multitenant.controller;

import com.saas.multitenant.dto.ProjectRequest;
import com.saas.multitenant.entity.Project;
import com.saas.multitenant.service.ProjectService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project createProject(@Valid @RequestBody ProjectRequest projectRequest,
                                 HttpServletRequest request) {

        Long tenantId = (Long) request.getAttribute("tenantId");
        return projectService.createProject(projectRequest, tenantId);
    }

    @GetMapping
    public List<Project> getProjects(HttpServletRequest request) {
        Long tenantId = (Long) request.getAttribute("tenantId");
        return projectService.getProjects(tenantId);
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id,
                                 @Valid @RequestBody ProjectRequest projectRequest,
                                 HttpServletRequest request) {

        Long tenantId = (Long) request.getAttribute("tenantId");
        return projectService.updateProject(id, projectRequest, tenantId);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id,
                                HttpServletRequest request) {

        Long tenantId = (Long) request.getAttribute("tenantId");
        projectService.deleteProject(id, tenantId);

        return "Project deleted successfully";
    }
}