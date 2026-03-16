package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.Issue;

@FeignClient(name = "Issue-Service",path = "/api/issues")
public interface IssueFeign {
	
	@GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getByProject(@PathVariable int projectId);

}
