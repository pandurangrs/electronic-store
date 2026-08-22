package com.lcwp.electronic.store.product.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.lcwp.electronic.store.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	// Seach

	List<Product> findByTitleContaining(String title, Pageable pageable);

	List<Product> findByIsActiveTrue();

	Page<Product> findByIsActiveTrue(Pageable pageable);

	Optional<Product> findByUuid(String productUuid);

	Page<Product> findByCategory(String categoryUuid, Pageable pageable);

	@Query("SELECT p FROM Product p WHERE p.category.uuid = :categoryUuid")
	Page<Product> findByCategoryUuid(@Param("categoryUuid") String categoryUuid, Pageable pageable);

	// other method
	// custom finder mentod
	// query methods

}
