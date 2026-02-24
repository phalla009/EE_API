package com.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.dto.UserResponse;
import com.api.entities.User;
import com.api.exception.ResourceNotFoundException;
import com.api.repo.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;

	public List<UserResponse> getAllUsers() {
		return userRepo.findAll().stream().map(UserResponse::new).toList();
	}

	public UserResponse getUserById(Integer id) {
		User user = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
		return new UserResponse(user);
	}

	/*
	 * public CategoryResponse getCategoryById(Integer id) { Category category =
	 * categoryRepo.findById(id) .orElseThrow(() -> new
	 * ResourceNotFoundException("Category not found with ID: " + id)); return new
	 * CategoryResponse(category); }
	 * 
	 * public CategoryResponse addCategory(PostCategoryDAO categoryDAO) { // Create
	 * entity from DAO Category category = new Category();
	 * category.setName(categoryDAO.getName());
	 * category.setDescription(categoryDAO.getDescription()); if
	 * (categoryDAO.getstatus() != null) {
	 * category.setStatus(categoryDAO.getstatus()); } // Save to database Category
	 * savedCategory = categoryRepo.save(category);
	 * 
	 * // Return response DTO return new CategoryResponse(savedCategory); }
	 * 
	 * public CategoryResponse updateCategory(Integer id, PostCategoryDAO
	 * categoryDAO) { Category category = categoryRepo.findById(id) .orElseThrow(()
	 * -> new ResourceNotFoundException("Category not found with ID: " + id));
	 * 
	 * category.setName(categoryDAO.getName());
	 * category.setDescription(categoryDAO.getDescription());
	 * 
	 * if (categoryDAO.getstatus() != null) {
	 * category.setStatus(categoryDAO.getstatus()); } Category updatedCategory =
	 * categoryRepo.save(category);
	 * 
	 * return new CategoryResponse(updatedCategory); }
	 * 
	 * 
	 * public void deleteCategory(Integer id) { Category category =
	 * categoryRepo.findById(id) .orElseThrow(() -> new
	 * ResourceNotFoundException("Category not found with ID: " + id));
	 * 
	 * try { categoryRepo.delete(category); } catch (Exception e) { throw new
	 * RuntimeException("Cannot delete category. It is linked to products."); } }
	 */
}
