package com.api.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.api.dto.UserResponse;
import com.api.entities.PostUserDAO;
import com.api.entities.Role;
import com.api.entities.User;
import com.api.exception.ResourceNotFoundException;
import com.api.repo.UserRepo;
import com.api.repo.RoleRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private RoleRepo roleRepo;

	public List<UserResponse> getAllUsers() {
		return userRepo.findAll().stream().map(UserResponse::new).toList();
	}

	public UserResponse getUserById(Integer id) {
		User user = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
		return new UserResponse(user);
	}

	public UserResponse addUser(PostUserDAO userDAO) {
		validateUniqueFields(null, userDAO);

		Role role = roleRepo.findById(userDAO.getRoleId())
				.orElseThrow(() -> new ResourceNotFoundException("Role not found"));

		User user = new User();
		user.setUsername(userDAO.getUsername());
		user.setEmail(userDAO.getEmail());
		user.setPhonenumber(userDAO.getPhonenumber());
		user.setPassword(userDAO.getPassword());
		user.setRole(role);
		user.setStatus(userDAO.getStatus());

		return new UserResponse(userRepo.save(user));
	}

	public UserResponse updateUser(Integer id, PostUserDAO userDAO) {
		User user = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

		validateUniqueFields(id, userDAO);

		user.setUsername(userDAO.getUsername());
		user.setEmail(userDAO.getEmail());
		user.setPhonenumber(userDAO.getPhonenumber());
		user.setStatus(userDAO.getStatus());

		if (userDAO.getPassword() != null && !userDAO.getPassword().isEmpty()) {
			user.setPassword(userDAO.getPassword());
		}

		if (userDAO.getRoleId() != null) {
			Role role = roleRepo.findById(userDAO.getRoleId())
					.orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + userDAO.getRoleId()));
			user.setRole(role);
		}

		return new UserResponse(userRepo.save(user));
	}

	public void deleteUser(Integer id) {
		User user = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
		userRepo.delete(user);
	}

	private void validateUniqueFields(Integer id, PostUserDAO userDAO) {
		userRepo.findByEmail(userDAO.getEmail()).ifPresent(existing -> {
			if (id == null || !existing.getId().equals(id)) {
				throw new ResponseStatusException(HttpStatus.CONFLICT,
						"Email '" + userDAO.getEmail() + "' is already in use.");
			}
		});
		userRepo.findByPhonenumber(userDAO.getPhonenumber()).ifPresent(existing -> {
			if (id == null || !existing.getId().equals(id)) {
				throw new ResponseStatusException(HttpStatus.CONFLICT,
						"Phone number '" + userDAO.getPhonenumber() + "' is already in use.");
			}
		});

		userRepo.findByUsername(userDAO.getUsername()).ifPresent(existing -> {
			if (id == null || !existing.getId().equals(id)) {
				throw new ResponseStatusException(HttpStatus.CONFLICT,
						"Username '" + userDAO.getUsername() + "' is already taken.");
			}
		});
	}
}