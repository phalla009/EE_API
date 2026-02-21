package com.api.service;

import java.io.File;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.api.dto.ProductResponse;
import com.api.entities.*;
import com.api.exception.ResourceNotFoundException;
import com.api.repo.CategoryRepo;
import com.api.repo.ProductRepo;

@Service
public class ProductService {

	@Autowired
	private ProductRepo productRepo;

	@Autowired
	private CategoryRepo categoryRepo;

	private final String uploadDir = new File("myApp/static").getAbsolutePath();

	public List<ProductResponse> getAllProducts() {
		var products = productRepo.findAll();
		return products.stream().map(ProductResponse::new).toList();
	}

	public ProductResponse getProductById(Integer id) {
		Product product = productRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

		return new ProductResponse(product);
	}

	public ProductResponse addProduct(PostProductDAO postProduct) throws Exception {
		if (postProduct.getName() == null || postProduct.getPrice() == null || postProduct.getCategory_id() == null) {
			throw new RuntimeException("Missing required fields: name, price, or category_id");
		}

		Category category = categoryRepo.findById(postProduct.getCategory_id())
				.orElseThrow(() -> new RuntimeException("Category not found with ID: " + postProduct.getCategory_id()));

		File dir = new File(uploadDir);
		if (!dir.exists())
			dir.mkdirs();

		Product product = new Product();
		product.setName(postProduct.getName());
		product.setSpecs(postProduct.getSpecs());
		product.setDescription(postProduct.getDescription());
		product.setPrice(postProduct.getPrice());
		product.setCategory(category);

		if (postProduct.getFile() != null) {
			for (MultipartFile file : postProduct.getFile()) {
				if (!file.isEmpty()) {

					String uniqueName = UUID.randomUUID() + "_" + file.getOriginalFilename();
					String filePath = Paths.get(uploadDir, uniqueName).toString();
					file.transferTo(new File(filePath));

					ProductImage img = new ProductImage();
					img.setImageUrl("/static/" + uniqueName);
					img.setProduct(product);
					product.getImages().add(img);
				}
			}
		}

		return new ProductResponse(productRepo.save(product));
	}

	public ProductResponse updateProduct(Integer id, PutProductDAO putProduct) throws Exception {
		if (putProduct.getName() == null || putProduct.getPrice() == null || putProduct.getCategory_id() == null) {
			throw new RuntimeException("Missing required fields: name, price, or category_id");
		}

		Product product = productRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

		Category category = categoryRepo.findById(putProduct.getCategory_id())
				.orElseThrow(() -> new RuntimeException("Category not found with ID: " + putProduct.getCategory_id()));

		product.setName(putProduct.getName());
		product.setPrice(putProduct.getPrice());
		product.setSpecs(putProduct.getSpecs());
		product.setDescription(putProduct.getDescription());
		product.setCategory(category);

		File dir = new File(uploadDir);
		if (!dir.exists())
			dir.mkdirs();

		List<ProductImage> existingImages = product.getImages();
		MultipartFile[] files = putProduct.getFile();

		if (files != null && files.length > 0) {

			for (int i = 0; i < files.length; i++) {

				MultipartFile file = files[i];

				if (!file.isEmpty()) {

					String uniqueName = UUID.randomUUID() + "_" + file.getOriginalFilename();
					File destination = new File(uploadDir, uniqueName);
					file.transferTo(destination);

					if (i < existingImages.size()) {

						ProductImage oldImg = existingImages.get(i);

						String oldFileName = oldImg.getImageUrl().replace("/static/", "");
						File oldFile = new File(uploadDir, oldFileName);
						if (oldFile.exists())
							oldFile.delete();

						oldImg.setImageUrl("/static/" + uniqueName);

					} else {

						ProductImage newImage = new ProductImage();
						newImage.setImageUrl("/static/" + uniqueName);
						newImage.setProduct(product);
						product.getImages().add(newImage);
					}
				}
			}
		}

		return new ProductResponse(productRepo.save(product));
	}

	public void deleteProduct(Integer id) {

		Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

		if (product.getImages() != null) {
			for (ProductImage img : product.getImages()) {

				String relativePath = img.getImageUrl().startsWith("/") ? img.getImageUrl().substring(1)
						: img.getImageUrl();

				File fileToDelete = new File("myApp", relativePath);
				if (fileToDelete.exists())
					fileToDelete.delete();
			}
		}

		productRepo.delete(product);
	}
}
