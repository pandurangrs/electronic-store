package com.lcwp.electronic.store.product.dao;

import org.springframework.data.domain.Page;

import com.lcwp.electronic.store.product.entity.Product;

public interface ProductDao {

	Product createProduct(Product product);

	Page<Product> getAll(int pageSize, int pageNumber, String sortBy, String sortDir);

	Page<Product> getAllLiveProduct(int pageSize, int pageNumber, String sortBy, String sortDir);

	Product getProduct(String productUuid);

	Product updateProduct(Product product);

	void deleteProduct(Product product);

	Page<Product> getProductsWithCategoryUuid(String categoryUuid, int pageSize, int pageNumber, String sortBy,
			String sortDir);

}
