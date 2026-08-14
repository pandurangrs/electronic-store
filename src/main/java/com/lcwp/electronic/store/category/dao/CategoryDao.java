package com.lcwp.electronic.store.category.dao;

import org.springframework.data.domain.Page;

import com.lcwp.electronic.store.category.entity.Category;

public interface CategoryDao {

	Category createCategory(Category category);

	Category getCategoryByUuid(String uuid);

	Category updateCategory(Category category);

	void deleteCategory(Category category);

	Page<Category> getAllCategories(int pageNumber, int pageSize, String sortBy, String sortDir);

}
