package com.api.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.api.entities.Product;

public class ProductResponse {

	private Integer id;
	private String name;
	private String category;
	private Double price;
	private String specs;
	private String description;
	private List<String> image;
	private LocalDateTime createdAt;

	public ProductResponse(Product product) {
		this.id = product.getId();
		this.name = product.getName();
		this.price = product.getPrice();
		this.category = product.getCategory() != null ? product.getCategory().getName() : null;
		this.specs = product.getSpecs();
		this.description = product.getDescription();
		this.createdAt = product.getCreatedAt();

		this.image = product.getImages().stream().map(img -> "http://localhost:8080" + img.getImageUrl())
				.collect(Collectors.toList());
	}

	// Getters & Setters
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getSpecs() {
		return specs;
	}

	public void setSpecs(String specs) {
		this.specs = specs;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<String> getImage() {
		return image;
	}

	public void setImage(List<String> image) {
		this.image = image;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
