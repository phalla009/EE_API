package com.api.controller;

import com.api.dto.UserResponse;
import com.api.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
//
//	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseEntity<CategoryResponse> createCategory(@ModelAttribute PostCategoryDAO categoryDAO) {
//		return ResponseEntity.ok(categoryService.addCategory(categoryDAO));
//	}
//
//	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseEntity<CategoryResponse> updateCategory(@PathVariable("id") Integer id,
//			@ModelAttribute PostCategoryDAO categoryDAO) {
//		CategoryResponse updatedCategory = categoryService.updateCategory(id, categoryDAO);
//		return ResponseEntity.ok(updatedCategory);
//	}
//
//	@DeleteMapping("/{id}")
//	public ResponseEntity<Map<String, String>> deleteCategory(@PathVariable("id") Integer id) {
//		categoryService.deleteCategory(id);
//		return ResponseEntity.ok(Map.of("message", "Category deleted successfully"));
//	}

}
