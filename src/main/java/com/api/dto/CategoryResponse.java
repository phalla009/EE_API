package com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import com.api.entities.Category;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponse {
	private Integer id;
	private String name;
	private String description;
	private String status;
	private LocalDateTime createdAt;

	public CategoryResponse(Category category) {
		this.id = category.getId();
		this.name = category.getName();
		this.description = category.getDescription() != null ? category.getDescription() : "";
		this.status = category.getStatus() != null ? category.getStatus() : "Active";
		this.createdAt = category.getCreatedAt() != null ? category.getCreatedAt() : LocalDateTime.now();
	}

}
