package com.lcwp.electronic.store.product.service.impl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.lcwp.electronic.store.category.dao.CategoryDao;
import com.lcwp.electronic.store.category.entity.Category;
import com.lcwp.electronic.store.common.helper.Helper;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.common.util.UuidUtil;
import com.lcwp.electronic.store.product.dao.ProductDao;
import com.lcwp.electronic.store.product.dto.ProductDto;
import com.lcwp.electronic.store.product.entity.Product;
import com.lcwp.electronic.store.product.model.ProductModel;
import com.lcwp.electronic.store.product.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductDao productDao;

	private final CategoryDao categoryDao;

	private final Mapper mapper;

	@Value("${product.profile.image.path}")
	private String productImagePath;

	@Override
	public ProductModel createProduct(ProductDto productDto) {
		log.info("Creating Product");
		Product product = mapper.map(productDto, Product.class);
		product.setUuid(UuidUtil.getUuid());
		product.setAddedDate(new Date());
		product = productDao.createProduct(product);

		return mapper.map(product, ProductModel.class);
	}

	@Override
	public PageableResponse<ProductModel> getAll(int pageSize, int pageNumber, String sortBy, String sortDir) {
		log.info("getting all products using pagination");
		Page<Product> page = productDao.getAll(pageSize, pageNumber, sortBy, sortDir);

		PageableResponse<ProductModel> pageableResponse = Helper.getPageableResponse(page, ProductModel.class);
		return pageableResponse;
	}

	@Override
	public PageableResponse<ProductModel> getAllLiveProducts(int pageSize, int pageNumber, String sortBy,
			String sortDir) {
		log.info("getting all live products using pagination");
		Page<Product> page = productDao.getAllLiveProduct(pageSize, pageNumber, sortBy, sortDir);
		PageableResponse<ProductModel> pageableResponse = Helper.getPageableResponse(page, ProductModel.class);

		return pageableResponse;
	}

	@Override
	public ProductModel getProduct(String productUuid) {
		log.info("getting products using uuid {}", productUuid);
		Product product = productDao.getProduct(productUuid);

		return mapper.map(product, ProductModel.class);
	}

	@Override
	public ProductModel updateProduct(ProductDto productDto, String productUuid) {
		Product product = productDao.getProduct(productUuid);
		product.setActive(productDto.isActive());
		product.setDescription(productDto.getDescription());
		product.setDiscount(productDto.getDiscount());
		product.setDiscountedPrice(productDto.getDiscountedPrice());
		product.setImageUrl(productDto.getImageUrl());
		product.setMrp(productDto.getMrp());
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setQuantity(productDto.getQuantity());
		product.setStock(productDto.isStock());
		product.setTax(product.getTax());
		product.setTitle(productDto.getTitle());
		product = productDao.updateProduct(product);
		return mapper.map(product, ProductModel.class);
	}

	@Override
	public void deleteProduct(String productUuid) {
		log.info("getting product using uuid for delete {}", productUuid);
		Product product = productDao.getProduct(productUuid);

		// Delete the user's profile image if it exists
		String fullPath = productImagePath + File.separator + product.getImageUrl();

		try {
			java.nio.file.Path path = Paths.get(fullPath);
			Files.delete(path);
		} catch (NoSuchFileException e) {
			log.info("File not found: " + fullPath);
			e.printStackTrace();
		} catch (IOException e) {
			log.error("Error deleting file: " + fullPath, e);
			e.printStackTrace();
		}

		productDao.deleteProduct(product);
	}

	@Override
	public List<ProductModel> searchByTitle(String title) {
		return null;
	}

	@Override
	public ProductModel updateProductImage(String productUuid, String uploadFile) {

		Product product = productDao.getProduct(productUuid);

		product.setImageUrl(uploadFile);

		return mapper.map(productDao.updateProduct(product), ProductModel.class);
	}

	// create product with category id
	@Override
	public ProductModel createProductWithCategory(ProductDto productDto, String categoryUuid) {

		Category category = categoryDao.getCategoryByUuid(categoryUuid);
		log.info("Creating Product");
		Product product = mapper.map(productDto, Product.class);
		product.setUuid(UuidUtil.getUuid());
		product.setAddedDate(new Date());
		product.setCategory(category);
		product = productDao.createProduct(product);
		return mapper.map(product, ProductModel.class);
	}

	@Override
	public ProductModel updateCategoryWithProduct(String categoryUuid, String productUuid) {

		Category category = categoryDao.getCategoryByUuid(categoryUuid);

		Product product = productDao.getProduct(productUuid);

		product.setCategory(category);

		return mapper.map(productDao.updateProduct(product), ProductModel.class);
	}

	@Override
	public PageableResponse<ProductModel> getProductsWithCategoryUuid(String categoryUuid, int pageSize, int pageNumber,
			String sortBy, String sortDir) {

		Page<Product> page = productDao.getProductsWithCategoryUuid(categoryUuid, pageSize, pageNumber, sortBy,
				sortDir);

		PageableResponse<ProductModel> pageableResponse = Helper.getPageableResponse(page, ProductModel.class);

		return pageableResponse;
	}
}
