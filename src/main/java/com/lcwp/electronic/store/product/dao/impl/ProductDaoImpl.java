package com.lcwp.electronic.store.product.dao.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lcwp.electronic.store.common.exception.ResourceNotFoundException;
import com.lcwp.electronic.store.product.dao.ProductDao;
import com.lcwp.electronic.store.product.entity.Product;
import com.lcwp.electronic.store.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@RequiredArgsConstructor
public class ProductDaoImpl implements ProductDao {

	private final ProductRepository productRepository;

	@Override
	public Product createProduct(Product product) {

		return productRepository.save(product);
	}

	@Override
	public Page<Product> getAll(int pageSize, int pageNumber, String sortBy, String sortDir) {

		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(--pageNumber, pageSize, sort);
		return productRepository.findAll(pageable);
	}

	@Override
	public Page<Product> getAllLiveProduct(int pageSize, int pageNumber, String sortBy, String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(--pageNumber, pageSize, sort);
		return productRepository.findByIsActiveTrue(pageable);
	}

	@Override
	public Product getProduct(String productUuid) {
		return productRepository.findByUuid(productUuid).orElseThrow(
				() -> new ResourceNotFoundException("product not found this product uuid : " + productUuid));
	}

	@Override
	public Product updateProduct(Product product) {
		return productRepository.save(product);
	}

	@Override
	public void deleteProduct(Product product) {
		productRepository.delete(product);
	}

	@Override
	public Page<Product> getProductsWithCategoryUuid(String categoryUuid, int pageSize, int pageNumber, String sortBy,
			String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(--pageNumber, pageSize, sort);
		return productRepository.findByCategoryUuid(categoryUuid, pageable);
	}

}
