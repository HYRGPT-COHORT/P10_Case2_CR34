package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectDto;
import com.deloitte.entity.Project;

public interface ProjectService {
	Project create(ProjectDto dto);

	List<Project> getAll();

	Project getById(int projectId);

	Project update(int projectId, ProjectDto dto);

	void delete(int projectId);
	
	List<Issue> getIssuesByProject(int projectId);
	
	List<Issue> getIssuesByProjectName(String projectName);
	
	List<Project> getByOwner(int ownerId);
}
