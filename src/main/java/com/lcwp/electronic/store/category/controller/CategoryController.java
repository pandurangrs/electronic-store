package com.lcwp.electronic.store.category.controller;

import java.io.IOException;
import java.io.InputStream;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lcwp.electronic.store.category.dto.CategoryDto;
import com.lcwp.electronic.store.category.model.CategoryModel;
import com.lcwp.electronic.store.category.service.CategoryService;
import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.service.FileService;
import com.lcwp.electronic.store.common.util.ImageResponse;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.product.dto.ProductDto;
import com.lcwp.electronic.store.product.model.ProductModel;
import com.lcwp.electronic.store.product.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping(UrlMapping.BASE_URL)
@RequiredArgsConstructor
public class CategoryController {

	private final CategoryService categoryService;

	private final ProductService productService;

	@Value("${category.profile.image.path}")
	private String imageUploadPath;

	private final FileService fileService;

	// create category
	@PostMapping(UrlMapping.CATEGORY)
	public ResponseEntity<CategoryModel> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
		log.info("Request to create category: {}", categoryDto);
		CategoryModel createdCategory = categoryService.createCategory(categoryDto);
		log.info("Category created successfully: {}", createdCategory);
		return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
	}

	// get all categories
	@GetMapping(UrlMapping.CATEGORY)
	public ResponseEntity<PageableResponse<CategoryModel>> getAllCategories(
			@RequestParam(defaultValue = "0", required = false) int pageNumber,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(defaultValue = "title", required = false) String sortBy,
			@RequestParam(defaultValue = "asc", required = false) String sortDir) {
		log.info("Request to get all categories with pageNumber: {}, pageSize: {}, sortBy: {}, sortDir: {}", pageNumber,
				pageSize, sortBy, sortDir);
		PageableResponse<CategoryModel> pageableResponse = categoryService.getAllCategories(pageNumber, pageSize,
				sortBy, sortDir);
		log.info("Categories fetched successfully.");
		return new ResponseEntity<>(pageableResponse, HttpStatus.OK);
	}

	// get single category by uuid
	@GetMapping(UrlMapping.CATEGORY_UUID)
	public ResponseEntity<CategoryModel> getCategoryByUuid(@PathVariable String categoryUuid) {
		log.info("Request to get category by uuid: {}", categoryUuid);
		CategoryModel categoryModel = categoryService.getCategoryByUuid(categoryUuid);
		log.info("Category fetched successfully: {}", categoryModel);
		return new ResponseEntity<>(categoryModel, HttpStatus.OK);
	}

	// update category by uuid
	@PutMapping(UrlMapping.CATEGORY_UUID)
	public ResponseEntity<CategoryModel> updateCategory(@PathVariable String categoryUuid,
			@Valid @RequestBody CategoryDto categoryDto) {
		log.info("Request to update category with uuid: {} and data: {}", categoryUuid, categoryDto);
		CategoryModel updatedCategory = categoryService.updateCategory(categoryUuid, categoryDto);
		log.info("Category updated successfully: {}", updatedCategory);
		return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
	}

	// delete category by uuid
	@DeleteMapping(UrlMapping.CATEGORY_UUID)
	public ResponseEntity<Void> deleteCategory(@RequestParam("categoryUuid") String categoryUuid) {
		log.info("Request to delete category by uuid: {}", categoryUuid);
		categoryService.deleteCategory(categoryUuid);
		log.info("Category deleted successfully.");
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	// Upload category image
	@PostMapping(UrlMapping.UPLOAD_CATEGORY_IMAGE)
	public ResponseEntity<ImageResponse> uploadCategoryImage(@RequestParam("categoryImage") MultipartFile multipartFile,
			@PathVariable String categoryUuid) throws IOException {
		log.info("Request to upload category image for categoryUuid: {}", categoryUuid);
		String uploadFile = fileService.uploadFile(multipartFile, imageUploadPath);

		categoryService.updateCategoryImage(categoryUuid, uploadFile);

		ImageResponse imageResponse = ImageResponse.builder().imageName(uploadFile)
				.message("Image uploaded successfully").success(true).status(HttpStatus.CREATED).build();

		return new ResponseEntity<>(imageResponse, HttpStatus.CREATED);

	}

	@GetMapping(UrlMapping.SERVE_CATEGORY_IMAGE)
	public ResponseEntity<Byte[]> serveCategoryImage(@PathVariable String categoryUuid, HttpServletResponse response)
			throws IOException {
		log.info("Request to serve category image for categoryUuid: {}", categoryUuid);
		CategoryModel categoryModel = categoryService.getCategoryByUuid(categoryUuid);

		log.info("Category Image Name: {}", categoryModel.getCoverImage());
		InputStream resource = fileService.getResource(imageUploadPath, categoryModel.getCoverImage());

		StreamUtils.copy(resource, response.getOutputStream());

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping(UrlMapping.CREATE_PRODUCT_WITH_CATEGORY)
	public ResponseEntity<ProductModel> createProductWithCategoryUuid(@RequestBody ProductDto productDto,
			@PathVariable String categoryUuid) {
		log.info("Request to create product with category: {}", productDto);

		ProductModel productModel = productService.createProductWithCategory(productDto, categoryUuid);

		return new ResponseEntity<>(productModel, HttpStatus.CREATED);

	}

	@PutMapping(UrlMapping.UPDATE_CATEGORY_WITH_PRODUCT)
	public ResponseEntity<ProductModel> updateCategoryInProduct(@PathVariable String categoryUuid,
			@PathVariable String productUuid) {
		log.info("Request to update category in product: {} {}", categoryUuid, productUuid);

		ProductModel productModel = productService.updateCategoryWithProduct(categoryUuid, productUuid);
		return new ResponseEntity<>(productModel, HttpStatus.OK);
	}

	@GetMapping(UrlMapping.GET_PRODUCTS_USING_CATEGORY_UUID)
	public ResponseEntity<PageableResponse<ProductModel>> getProductsUsingCategoryUuid(
			@PathVariable String categoryUuid, @RequestParam(defaultValue = "1", required = false) int pageNumber,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(defaultValue = "title", required = false) String sortBy,
			@RequestParam(defaultValue = "asc", required = false) String sortDir) {
		PageableResponse<ProductModel> pageableResponse = productService.getProductsWithCategoryUuid(categoryUuid,
				pageSize, pageNumber, sortBy, sortDir);
		
		return new ResponseEntity<>(pageableResponse,HttpStatus.OK);

	}

}
