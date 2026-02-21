package com.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.dto.CategoryResponse;
import com.api.dto.ProductResponse;
import com.api.entities.Category;
import com.api.entities.PostCategoryDAO;
import com.api.entities.Product;
import com.api.repo.CategoryRepo;
import com.api.exception.ResourceNotFoundException;

import lombok.var;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepo categoryRepo;

	public List<CategoryResponse> getAllCategories() {
		var category = categoryRepo.findAll();
		return category.stream().map(CategoryResponse::new).toList();
	}

	public CategoryResponse getCategoryById(Integer id) {
		Category category = categoryRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
		return new CategoryResponse(category);
	}

	public CategoryResponse addCategory(PostCategoryDAO categoryDAO) {
		// Create entity from DAO
		Category category = new Category();
		category.setName(categoryDAO.getName());
		category.setDescription(categoryDAO.getDescription());
		if (categoryDAO.getstatus() != null) {
			category.setStatus(categoryDAO.getstatus());
		}
		// Save to database
		Category savedCategory = categoryRepo.save(category);

		// Return response DTO
		return new CategoryResponse(savedCategory);
	}

	public CategoryResponse updateCategory(Integer id, PostCategoryDAO categoryDAO) {
		Category category = categoryRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));

		category.setName(categoryDAO.getName());
		category.setDescription(categoryDAO.getDescription());

		if (categoryDAO.getstatus() != null) {
			category.setStatus(categoryDAO.getstatus());
		}
		Category updatedCategory = categoryRepo.save(category);

		return new CategoryResponse(updatedCategory);
	}
	

	public void deleteCategory(Integer id) {
		Category category = categoryRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));

		try {
			categoryRepo.delete(category);
		} catch (Exception e) {
			throw new RuntimeException("Cannot delete category. It is linked to products.");
		}
	}
}
