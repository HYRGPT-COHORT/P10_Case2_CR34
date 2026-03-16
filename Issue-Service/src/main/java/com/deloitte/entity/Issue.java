package com.deloitte.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "issue")
public class Issue {

	@Id
	@TableGenerator(name = "issue_gen", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "issue_gen")
	private int id;

	@Column(name = "project", nullable = false)
	private int project;

	@Column(name = "created_by", nullable = false)
	private int createdBy;

	@Column(name = "assignee")
	private Integer assignee;

	@Column(name = "created_on")
	private LocalDate createdOn;

	@Column(name = "last_updated")
	private LocalDate lastUpdated;

	@Column(name = "summary", length = 255)
	private String summary;

	@Column(name = "description", length = 255)
	private String description;

	@Enumerated(EnumType.STRING)
	@Column(name = "priority", length = 30)
	private IssuePriority priority;

	@Enumerated(EnumType.STRING)
	@Column(name = "status", length = 30)
	private IssueStatus status;

	@Enumerated(EnumType.STRING)
	@Column(name = "type", length = 30)
	private IssueType type;

	@Column(name = "sprint", length = 255)
	private String sprint;

	@Column(name = "story_point")
	private Integer storyPoint;

	@Column(name = "tags", length = 255)
	private String tags;

	@PrePersist
	void onCreate() {
		LocalDate now = LocalDate.now();
		if (createdOn == null)
			createdOn = now;
		lastUpdated = now;
		if (status == null)
			status = IssueStatus.OPEN;
	}

	@PreUpdate
	void onUpdate() {
		lastUpdated = LocalDate.now();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getProject() {
		return project;
	}

	public void setProject(int project) {
		this.project = project;
	}

	public int getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getAssignee() {
		return assignee;
	}

	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}

	public LocalDate getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}

	public LocalDate getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public IssuePriority getPriority() {
		return priority;
	}

	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}

	public IssueStatus getStatus() {
		return status;
	}

	public void setStatus(IssueStatus status) {
		this.status = status;
	}

	public IssueType getType() {
		return type;
	}

	public void setType(IssueType type) {
		this.type = type;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public Integer getStoryPoint() {
		return storyPoint;
	}

	public void setStoryPoint(Integer storyPoint) {
		this.storyPoint = storyPoint;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}
}
