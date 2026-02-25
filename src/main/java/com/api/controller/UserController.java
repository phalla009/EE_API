package com.api.controller;

import com.api.dto.RoleResponse;
import com.api.dto.UserResponse;
import com.api.entities.PostRoleDAO;
import com.api.entities.PostUserDAO;
import com.api.entities.User;
import com.api.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping
	public ResponseEntity<List<UserResponse>> getAllUsers() {
		List<UserResponse> users = userService.getAllUsers();
		return ResponseEntity.ok(users);
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUser(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(userService.getUserById(id));
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<UserResponse> createUser(@ModelAttribute PostUserDAO userDAO) {
		return ResponseEntity.ok(userService.addUser(userDAO));
	}

	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<UserResponse> updateUser(@PathVariable("id") Integer id, @ModelAttribute PostUserDAO userDAO) {
		return ResponseEntity.ok(userService.updateUser(id, userDAO));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> deleteUser(@PathVariable("id") Integer id) {
		userService.deleteUser(id);
		return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
	}
}
