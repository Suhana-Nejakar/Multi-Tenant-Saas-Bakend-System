package com.saas.multitenant.service;

import com.saas.multitenant.dto.ProjectRequest;
import com.saas.multitenant.entity.Project;
import com.saas.multitenant.entity.Tenant;
import com.saas.multitenant.exception.ResourceNotFoundException;
import com.saas.multitenant.repository.ProjectRepository;
import com.saas.multitenant.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TenantRepository tenantRepository;

    public ProjectService(ProjectRepository projectRepository,
                          TenantRepository tenantRepository) {
        this.projectRepository = projectRepository;
        this.tenantRepository = tenantRepository;
    }

    public Project createProject(ProjectRequest request, Long tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));

        Project project = new Project();
        project.setProjectName(request.getProjectName());
        project.setDescription(request.getDescription());
        project.setTenant(tenant);

        return projectRepository.save(project);
    }

    public List<Project> getProjects(Long tenantId) {
        return projectRepository.findByTenantId(tenantId);
    }

    public Project updateProject(Long id, ProjectRequest request, Long tenantId) {
        Project project = projectRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found for this tenant"));

        project.setProjectName(request.getProjectName());
        project.setDescription(request.getDescription());

        return projectRepository.save(project);
    }

    public void deleteProject(Long id, Long tenantId) {
        Project project = projectRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found for this tenant"));

        projectRepository.delete(project);
    }
}