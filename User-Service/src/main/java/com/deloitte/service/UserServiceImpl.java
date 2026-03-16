package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueClient;
import com.deloitte.dto.Issue;
import com.deloitte.dto.SignUpDto;
import com.deloitte.entity.Role;
import com.deloitte.entity.User;
import com.deloitte.exception.InvalidCredentialsException;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	IssueClient issueClient;

	@Override
	public User signUp(SignUpDto dto) {
		if (dto == null)
			return null;
		if (dto.getName() == null || dto.getName().isBlank())
			return null;
		if (dto.getEmail() == null || dto.getEmail().isBlank())
			return null;
		if (dto.getPassword() == null || dto.getPassword().isBlank())
			return null;
		if (dto.getRole() == null || dto.getRole().isBlank())
			return null;

		User existing = userRepository.findByEmail(dto.getEmail());
		if (existing != null)
			return null;

		Role role = parseRole(dto.getRole()); // string equals checks

		User user = new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setProfile(dto.getProfile());
		user.setRole(role);

		return userRepository.save(user);
	}

	private Role parseRole(String roleStr) {
		String r = roleStr.trim();

		if (r.equalsIgnoreCase("PROJECT_OWNER") || r.equalsIgnoreCase("PROJECT OWNER")) {
			return Role.PROJECT_OWNER;
		}
		if (r.equalsIgnoreCase("ASSIGNEE")) {
			return Role.ASSIGNEE;
		}
		return null;
	}

	@Override
	public User login(String email, String password) {
		User user = userRepository.findByEmailAndPassword(email, password);
		if(user == null) {
			throw new InvalidCredentialsException("Invalid Email or Password");
		}
		return user;
	}

	@Override
	public List<User> viewAll() {
		return userRepository.findAll();
	}

	@Override
	public User profile(int userId) {
		return userRepository.findById(userId).orElse(null);
	}

	@Override
	public List<Issue> getIssuesAssignedToUser(int userId) {
		User u = profile(userId);
        if (u == null) return null; 

        ResponseEntity<List<Issue>> resp = issueClient.getByAssignee(userId);
        if (!resp.getStatusCode().is2xxSuccessful()) return null; 
        return resp.getBody();
	}

	@Override
	public List<Issue> getIssuesAssignedToUsername(String username) {
	    if (username == null || username.isBlank()) return null;

	    User u = userRepository.findByName(username); 
	    if (u == null) return null;

	    ResponseEntity<List<Issue>> resp = issueClient.getByAssignee(u.getUserId()); 
	    if (!resp.getStatusCode().is2xxSuccessful()) return null;

	    return resp.getBody();
	}
	
	}
 
