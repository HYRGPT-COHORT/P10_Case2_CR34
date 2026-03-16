package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Issue;

public interface IssueService {
	Issue create(IssueDto dto);

	List<Issue> getAll();

	Issue getById(int id);

	Issue update(int id, IssueDto dto);
	
	List<Issue> getByAssignee(int userId);
	
	List<Issue> getByProject(int projectId);
	
	List<Issue> getByOwner(int ownerId);
}