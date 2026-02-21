package com.api.controller;

import com.api.dto.CategoryResponse;
import com.api.entities.PostCategoryDAO;
import com.api.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	@GetMapping
	public ResponseEntity<List<CategoryResponse>> getAllCategories() {
		List<CategoryResponse> category = categoryService.getAllCategories();
		return ResponseEntity.ok(category);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoryResponse> getCategory(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(categoryService.getCategoryById(id));
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<CategoryResponse> createCategory(@ModelAttribute PostCategoryDAO categoryDAO) {
		return ResponseEntity.ok(categoryService.addCategory(categoryDAO));
	}

	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<CategoryResponse> updateCategory(@PathVariable("id") Integer id,
			@ModelAttribute PostCategoryDAO categoryDAO) {
		CategoryResponse updatedCategory = categoryService.updateCategory(id, categoryDAO);
		return ResponseEntity.ok(updatedCategory);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> deleteCategory(@PathVariable("id") Integer id) {
		categoryService.deleteCategory(id);
		return ResponseEntity.ok(Map.of("message", "Category deleted successfully"));
	}

}
