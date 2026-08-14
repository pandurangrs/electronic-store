package com.lcwp.electronic.store.category.service;

import com.lcwp.electronic.store.category.dto.CategoryDto;
import com.lcwp.electronic.store.category.model.CategoryModel;
import com.lcwp.electronic.store.common.util.PageableResponse;

public interface CategoryService {

	// create category
	CategoryModel createCategory(CategoryDto categoryDtos);

	// get all categories
	PageableResponse<CategoryModel> getAllCategories(int pageNumber,int pageSize,String sortBy,String sortDir);

	// get single category by uuid
	CategoryModel getCategoryByUuid(String uuid);

	// update category by uuid
	CategoryModel updateCategory(String categoryUuid, CategoryDto categoryDtos);

	// delete category by uuid
	void deleteCategory(String categoryUuid);

	void updateCategoryImage(String categoryUuid, String uploadFile);
	
	//get filtered categories by pagination

}
