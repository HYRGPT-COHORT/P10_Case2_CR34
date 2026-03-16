package com.deloitte.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

@RestController
@RequestMapping("${endpoint.issue.root}")
public class IssueController {
	private static final Logger logger = LoggerFactory.getLogger(IssueController.class);
	@Autowired
	private IssueService issueService;

	@PostMapping("${endpoint.issue.create}")
	public ResponseEntity<Issue> create(@RequestBody IssueDto dto) {
		logger.info("Creating new issue");
		Issue created = issueService.create(dto);
		if (created == null) {
			logger.warn("Issue creation failed");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		logger.info("Issue created successfully with id: {}", created.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@GetMapping("${endpoint.issue.getAll}")
	public ResponseEntity<List<Issue>> getAll() {
		logger.info("Fetching all issues");
		return ResponseEntity.ok(issueService.getAll());
	}

	@GetMapping("${endpoint.issue.getById}")
	public ResponseEntity<Issue> getById(@PathVariable int id) {
		logger.info("Fetching issue with id: {}", id);
		Issue issue = issueService.getById(id);
		if (issue == null) {
			logger.warn("Issue not found with id: {}", id);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(issue);
	}

	@PutMapping("${endpoint.issue.update}")
	public ResponseEntity<Issue> update(@PathVariable int id, @RequestBody IssueDto dto) {
		logger.info("Updating issue with id: {}", id);
		Issue updated = issueService.update(id, dto);
		if (updated == null) {
			logger.warn("Issue not found for update with id: {}", id);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		logger.info("Issue updated successfully with id: {}", id);
		return ResponseEntity.ok(updated);
	}

	@GetMapping("${endpoint.issue.assignee}")
	public ResponseEntity<List<Issue>> getByAssignee(@PathVariable int userId) {
		logger.info("Fetching issues assigned to user id: {}", userId);
		return ResponseEntity.ok(issueService.getByAssignee(userId));
	}

	@GetMapping("${endpoint.issue.project}")
	public ResponseEntity<List<Issue>> getByProject(@PathVariable int projectId) {
		logger.info("Fetching issues for project id: {}", projectId);
		return ResponseEntity.ok(issueService.getByProject(projectId));
	}

    @GetMapping("${endpoint.issue.owner}")
    public ResponseEntity<List<Issue>> getByOwner(@PathVariable int ownerId) {
    logger.info("Fetching issues created by owner id: {}", ownerId);
    return ResponseEntity.ok(issueService.getByOwner(ownerId));
    }
}
