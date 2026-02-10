package com.hartford.MTM.service;

import com.hartford.MTM.entity.Project;
import com.hartford.MTM.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private  final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public void saveProject(Project projectObj) {
        projectRepository.save(projectObj);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}
