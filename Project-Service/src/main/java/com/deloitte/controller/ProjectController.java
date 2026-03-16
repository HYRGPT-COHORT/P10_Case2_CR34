package com.deloitte.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectDto;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

@RestController
@RequestMapping("${endpoint.project.root}")
public class ProjectController {
	private static final Logger logger = LoggerFactory.getLogger(ProjectController.class);
	
	@Autowired
	private ProjectService projectService;

	@PostMapping
	public ResponseEntity<Project> createProject(@RequestBody ProjectDto dto) {
		logger.info("Creating project with name: {}", dto.getProjectName());
		Project created = projectService.create(dto);
		if (created == null) {
			logger.warn("Project creation failed");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		logger.info("Project created successfully with id: {}", created.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@GetMapping
	public ResponseEntity<List<Project>> getAllProjects() {
		logger.info("Fetching all projects");
		return ResponseEntity.ok(projectService.getAll());
	}

	@GetMapping("${endpoint.project.getById}")
	public ResponseEntity<Project> getProject(@PathVariable int projectId) {
		logger.info("Fetching project with id: {}", projectId);
		Project p = projectService.getById(projectId);
		if (p == null) {
			logger.warn("Project not found with id: {}", projectId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(p);
	}

	@PutMapping("${endpoint.project.update}")
	public ResponseEntity<Project> updateProject(@PathVariable int projectId, @RequestBody ProjectDto dto) {
		logger.info("Updating project with id: {}", projectId);
		Project updated = projectService.update(projectId, dto);
		if (updated == null) {
			logger.warn("Project not found for update with id: {}", projectId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		logger.info("Project updated successfully with id: {}", projectId);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("${endpoint.project.delete}")
	public ResponseEntity<String> deleteProject(@PathVariable int projectId) {
		logger.info("Deleting project with id: {}", projectId);
		Project existing = projectService.getById(projectId);
		if (existing == null) {
			logger.warn("Project not found for deletion: {}", projectId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Project not found: " + projectId);
		}
		projectService.delete(projectId);
		logger.info("Project deleted successfully: {}", projectId);
		return ResponseEntity.ok("Project deleted: " + projectId);
	}

	@GetMapping("${endpoint.project.issues}")
	public ResponseEntity<List<Issue>> getIssuesByProject(@PathVariable int projectId) {
		logger.info("Fetching issues for project id: {}", projectId);
		List<Issue> issues = projectService.getIssuesByProject(projectId);
		if (issues == null) {
			logger.warn("Project not found while fetching issues: {}", projectId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		logger.info("Found {} issues for project {}", issues.size(), projectId);
		return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.project.issuesByName}")
	public ResponseEntity<List<Issue>> getIssuesByProjectName(@PathVariable String projectName) {
		logger.info("Fetching issues for project name: {}", projectName);
		List<Issue> issues = projectService.getIssuesByProjectName(projectName);
		if (issues == null) {
			logger.warn("Project not found with name: {}", projectName);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.project.byOwner}")
	public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable int ownerId) {
		logger.info("Fetching projects owned by user id: {}", ownerId);
		return ResponseEntity.ok(projectService.getByOwner(ownerId));
	}
}
