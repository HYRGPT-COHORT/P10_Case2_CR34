package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	private ProjectRepository projectRepository;
	
	@Autowired
	private IssueFeign issueFeign;

	@Override
	public Project create(ProjectDto dto) {
		Project p = new Project();
		p.setProjectName(dto.getProjectName());
		p.setStartDate(dto.getStartDate());
		p.setEndDate(dto.getEndDate());
		p.setProjectOwner(dto.getProjectOwner());
		return projectRepository.save(p);
	}

	@Override
	public List<Project> getAll() {
		return projectRepository.findAll();
	}

	@Override
	public Project getById(int projectId) {
		return projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found: " + projectId));
	}

	@Override
	public Project update(int projectId, ProjectDto dto) {
		Project p = getById(projectId);
		p.setProjectName(dto.getProjectName());
		p.setStartDate(dto.getStartDate());
		p.setEndDate(dto.getEndDate());
		p.setProjectOwner(dto.getProjectOwner());
		return projectRepository.save(p);
	}

	@Override
	public void delete(int projectId) {
		Project p = getById(projectId);
		projectRepository.delete(p);
	}

	@Override
	public List<Issue> getIssuesByProject(int projectId) {
		if (!projectRepository.existsById(projectId)) return null;

	    ResponseEntity<List<com.deloitte.dto.Issue>> resp = issueFeign.getByProject(projectId);
	    if (!resp.getStatusCode().is2xxSuccessful()) return null;

	    return resp.getBody();
	}

	@Override
	public List<Issue> getIssuesByProjectName(String projectName) {
		if (projectName == null || projectName.isBlank()) return null;

	    Project p = projectRepository.findByProjectName(projectName);
	    if (p == null) return null;

	    ResponseEntity<List<com.deloitte.dto.Issue>> resp = issueFeign.getByProject(p.getId()); // or getProjectId()
	    if (!resp.getStatusCode().is2xxSuccessful()) return null;

	    return resp.getBody();
	}

	@Override
	public List<Project> getByOwner(int ownerId) {
	    return projectRepository.findByProjectOwner(ownerId);
	}
}
