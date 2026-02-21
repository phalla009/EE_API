package com.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.api.dto.ProductResponse;
import com.api.entities.PostProductDAO;
import com.api.entities.Product;
import com.api.entities.Category;
import com.api.entities.ProductImage;
import com.api.entities.PutProductDAO;
import com.api.repo.CategoryRepo;
import com.api.repo.ProductRepo;
import com.api.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductRepo productRepo;
	@Autowired
	private CategoryRepo categoryRepo;
	@Autowired
	private ProductService productService;

//	http://localhost:8080/swagger-ui/index.html
	@GetMapping
	public ResponseEntity<?> getAll() {

		var response = productService.getAllProducts();

		if (response.isEmpty()) {
			return ResponseEntity.status(404).body(Map.of("message", "Products list is empty"));
		}

		return ResponseEntity.ok(response);
	}
	

	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable("id") Integer id) {
		ProductResponse response = productService.getProductById(id);
		return ResponseEntity.ok(response);
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addProduct(@ModelAttribute PostProductDAO postProduct) {

		try {
			return ResponseEntity.ok(Map.of("success", true, "message", "Product added successfully", "product",
					productService.addProduct(postProduct)));
		} catch (Exception e) {
			return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
		}
	}

	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateProduct(@PathVariable("id") Integer id, @ModelAttribute PutProductDAO putProduct) {

		try {
			return ResponseEntity.ok(Map.of("success", true, "message", "Product updated successfully", "product",
					productService.updateProduct(id, putProduct)));
		} catch (Exception e) {
			return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteById(@PathVariable("id") Integer id) {
		try {
			productService.deleteProduct(id);
			return ResponseEntity.ok(Map.of("message", "Product deleted Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
		}
	}

}
