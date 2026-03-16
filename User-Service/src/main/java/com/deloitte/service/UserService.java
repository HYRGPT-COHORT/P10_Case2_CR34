package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.dto.SignUpDto;
import com.deloitte.entity.User;

public interface UserService {

    User signUp(SignUpDto dto);

    User login(String email, String password);

    List<User> viewAll();

    User profile(int userId);
    
    List<Issue> getIssuesAssignedToUser(int userId);
    
    List<Issue> getIssuesAssignedToUsername(String username);
}
 