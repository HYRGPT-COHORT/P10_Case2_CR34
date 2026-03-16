package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.*;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Override
    public Issue create(IssueDto dto) {
        if (dto == null) return null;
        if (dto.getProject() == null || dto.getProject() <= 0) return null;
        if (dto.getCreatedBy() == null || dto.getCreatedBy() <= 0) return null;
        if (dto.getSummary() == null || dto.getSummary().isBlank()) return null;

        Issue issue = new Issue();
        issue.setProject(dto.getProject());
        issue.setCreatedBy(dto.getCreatedBy());
        issue.setAssignee(dto.getAssignee());
        issue.setSummary(dto.getSummary());
        issue.setDescription(dto.getDescription());
        issue.setSprint(dto.getSprint());
        issue.setStoryPoint(dto.getStoryPoint());
        issue.setTags(dto.getTags());

        IssuePriority p = parsePriority(dto.getPriority());
        IssueStatus s = parseStatus(dto.getStatus());
        IssueType t = parseType(dto.getType());

        if (dto.getPriority() != null && p == null) return null;
        if (dto.getStatus() != null && s == null) return null;
        if (dto.getType() != null && t == null) return null;

        issue.setPriority(p);
        issue.setStatus(s); // if null -> @PrePersist sets OPEN
        issue.setType(t);

        return issueRepository.save(issue);
    }

    @Override
    public List<Issue> getAll() {
        return issueRepository.findAll();
    }

    @Override
    public Issue getById(int id) {
        return issueRepository.findById(id).orElseThrow(() -> new IssueNotFoundException("Issue not found: " + id));
    }

    @Override
    public Issue update(int id, IssueDto dto) {
        if (dto == null) return null;

        Issue issue = issueRepository.findById(id).orElse(null);
        if (issue == null) return null;

        if (dto.getProject() != null && dto.getProject() > 0) issue.setProject(dto.getProject());
        if (dto.getCreatedBy() != null && dto.getCreatedBy() > 0) issue.setCreatedBy(dto.getCreatedBy());
        if (dto.getAssignee() != null) issue.setAssignee(dto.getAssignee());

        if (dto.getSummary() != null) issue.setSummary(dto.getSummary());
        if (dto.getDescription() != null) issue.setDescription(dto.getDescription());
        if (dto.getSprint() != null) issue.setSprint(dto.getSprint());
        if (dto.getStoryPoint() != null) issue.setStoryPoint(dto.getStoryPoint());
        if (dto.getTags() != null) issue.setTags(dto.getTags());

        if (dto.getPriority() != null) {
            IssuePriority p = parsePriority(dto.getPriority());
            if (p == null) return null;
            issue.setPriority(p);
        }

        if (dto.getStatus() != null) {
            IssueStatus s = parseStatus(dto.getStatus());
            if (s == null) return null;
            issue.setStatus(s);
        }

        if (dto.getType() != null) {
            IssueType t = parseType(dto.getType());
            if (t == null) return null;
            issue.setType(t);
        }

        return issueRepository.save(issue);
    }

    private IssuePriority parsePriority(String v) {
        if (v == null || v.isBlank()) return null;
        String s = normalize(v);
        if (s.equals("LOW")) return IssuePriority.LOW;
        if (s.equals("MEDIUM")) return IssuePriority.MEDIUM;
        if (s.equals("HIGH")) return IssuePriority.HIGH;
        return null;
    }

    private IssueStatus parseStatus(String v) {
        if (v == null || v.isBlank()) return null;
        String s = normalize(v);
        if (s.equals("OPEN")) return IssueStatus.OPEN;
        if (s.equals("IN_PROGRESS")) return IssueStatus.IN_PROGRESS;
        if (s.equals("DONE")) return IssueStatus.DONE;
        return null;
    }

    private IssueType parseType(String v) {
        if (v == null || v.isBlank()) return null;
        String s = normalize(v);
        if (s.equals("BUG")) return IssueType.BUG;
        if (s.equals("TASK")) return IssueType.TASK;
        if (s.equals("STORY")) return IssueType.STORY;
        return null;
    }

    private String normalize(String v) {
        return v.trim().toUpperCase().replace(' ', '_');
    }

    
    
	@Override
	public List<Issue> getByAssignee(int userId) {
		return issueRepository.findByAssignee(userId);
	}

	@Override
	public List<Issue> getByProject(int projectId) {
	   return issueRepository.findByProject(projectId);
		
	}

	@Override
	public List<Issue> getByOwner(int ownerId) {
		return issueRepository.findByCreatedBy(ownerId);
	}
}
