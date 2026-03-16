package com.deloitte.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.deloitte.dto.Issue;
import com.deloitte.dto.LoginDto;
import com.deloitte.dto.SignUpDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

@RestController
@RequestMapping("${endpoint.user.root}")
public class UserController {
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private UserService userService;

	@PostMapping("${endpoint.user.signup}")
	public ResponseEntity<String> createUser(@RequestBody SignUpDto dto) {
		logger.info("Sign up request received for email: {}", dto.getEmail());
		User saved = userService.signUp(dto);
		if (saved == null) {
			logger.warn("Sign up failed for email: {}", dto.getEmail());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid details / Email exists / Invalid role");
		}
		logger.info("User created successfully with id: {}", saved.getUserId());
		return ResponseEntity.status(HttpStatus.CREATED).body("Sign Up Successful!");
	}

	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
		logger.info("Fetching all users");
		return ResponseEntity.ok(userService.viewAll());
	}

	@GetMapping("${endpoint.user.getById}")
	public ResponseEntity<User> getUserById(@PathVariable int userId) {
		logger.info("Fetching user with id: {}", userId);
		User u = userService.profile(userId);
		if (u == null) {
			logger.warn("User not found with id: {}", userId);
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(u);
	}

	@PostMapping("${endpoint.user.login}")
	public ResponseEntity<String> login(@RequestBody LoginDto loginDto) {
		logger.info("Login attempt for email: {}", loginDto.getEmail());
		User u = userService.login(loginDto.getEmail(), loginDto.getPassword());
		if (u != null) {
			logger.info("Login successful for email: {}", loginDto.getEmail());
			return ResponseEntity.ok("Sign in Successful");
		}
		logger.warn("Invalid login attempt for email: {}", loginDto.getEmail());
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
	}

	@GetMapping("${endpoint.user.getIssues}")
	public ResponseEntity<List<Issue>> getIssuesAssignedToUser(@PathVariable int userId) {
		logger.info("Fetching issues assigned to user id: {}", userId);
		List<Issue> issues = userService.getIssuesAssignedToUser(userId);
		if (issues == null) {
			logger.warn("User not found while fetching issues. userId: {}", userId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		logger.info("Found {} issues assigned to user {}", issues.size(), userId);
		return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.user.getIssuesByUsername}")
	public ResponseEntity<List<Issue>> getIssuesByUsername(@PathVariable String username) {
		logger.info("Fetching issues assigned to username: {}", username);
		List<Issue> issues = userService.getIssuesAssignedToUsername(username);
		if (issues == null) {
			logger.warn("User not found with username: {}", username);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		logger.info("Found {} issues for username {}", issues.size(), username);
		return ResponseEntity.ok(issues);
	}
}
