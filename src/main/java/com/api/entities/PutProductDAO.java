package com.api.entities;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PutProductDAO {

	private String name;
	private Double price;
	private String specs;
	private String description;
	private Integer category_id;
	private MultipartFile[] file;

}
