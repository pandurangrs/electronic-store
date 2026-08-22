package com.lcwp.electronic.store.category.dao.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lcwp.electronic.store.category.dao.CategoryDao;
import com.lcwp.electronic.store.category.entity.Category;
import com.lcwp.electronic.store.category.repository.CategoryRepository;
import com.lcwp.electronic.store.common.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CategoryDaoImpl implements CategoryDao {

	private final CategoryRepository categoryRepository;

	@Override
	public Category createCategory(Category category) {
		return categoryRepository.save(category);
	}

	@Override
	public Category getCategoryByUuid(String uuid) {
		return categoryRepository.findByUuid(uuid)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with uuid: " + uuid));
	}

	@Override
	public Category updateCategory(Category category) {
		return categoryRepository.save(category);
	}

	@Override
	public void deleteCategory(Category category) {
		categoryRepository.delete(category);
	}

	@Override
	public Page<Category> getAllCategories(int pageNumber, int pageSize, String sortBy, String sortDir) {
		Sort sort = (sortDir.equalsIgnoreCase("desc")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending());
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

		return categoryRepository.findAll(pageable);

	}

}
