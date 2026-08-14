package com.lcwp.electronic.store.category.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.lcwp.electronic.store.category.dao.CategoryDao;
import com.lcwp.electronic.store.category.dto.CategoryDto;
import com.lcwp.electronic.store.category.entity.Category;
import com.lcwp.electronic.store.category.model.CategoryModel;
import com.lcwp.electronic.store.category.service.CategoryService;
import com.lcwp.electronic.store.common.helper.Helper;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.common.util.UuidUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

	private final CategoryDao categoryDao;

	private final Mapper mapper;

	// create category
	@Override
	public CategoryModel createCategory(CategoryDto categoryDtos) {
		log.info("Creating category with title: {}", categoryDtos.getTitle());
		Category category = mapper.map(categoryDtos, Category.class);

		category.setUuid(UuidUtil.getUuid());
		category = categoryDao.createCategory(category);

		log.info("Category saved Successfully.");
		return mapper.map(category, CategoryModel.class);
	}

	// get all categories
	@Override
	public PageableResponse<CategoryModel> getAllCategories(int pageNumber, int pageSize, String sortBy,
			String sortDir) {

		log.info("Fetching all categories with pageNumber: {}, pageSize: {}, sortBy: {}, sortDir: {}", pageNumber,
				pageSize, sortBy, sortDir);

		Page<Category> categoriesPage = categoryDao.getAllCategories(pageNumber, pageSize, sortBy, sortDir);

		log.info("Categories fetched Successfully.");
		PageableResponse<CategoryModel> pageableResponse = Helper.getPageableResponse(categoriesPage,
				CategoryModel.class);
		return pageableResponse;
	}

	// get single category by uuid
	@Override
	public CategoryModel getCategoryByUuid(String uuid) {
		log.info("Fetching category with uuid: {}", uuid);

		Category category = categoryDao.getCategoryByUuid(uuid);
		log.info("Category fetched Successfully.");
		return mapper.map(category, CategoryModel.class);
	}

	// update category by uuid
	@Override
	public CategoryModel updateCategory(String categoryUuid, CategoryDto categoryDtos) {
		log.info("Updating category with uuid: {}", categoryUuid);
		Category category = categoryDao.getCategoryByUuid(categoryUuid);

		category.setTitle(categoryDtos.getTitle());
		category.setDescription(categoryDtos.getDescription());
		category.setCoverImage(categoryDtos.getCoverImage());

		category = categoryDao.updateCategory(category);

		return mapper.map(category, CategoryModel.class);
	}

	// delete category by uuid
	@Override
	public void deleteCategory(String categoryUuid) {

		log.info("Deleting category with uuid: {}", categoryUuid);
		Category category = categoryDao.getCategoryByUuid(categoryUuid);

		categoryDao.deleteCategory(category);
		log.info("Category deleted Successfully.");
	}

	@Override
	public void updateCategoryImage(String categoryUuid, String uploadFile) {
		log.info("Updating category image for categoryUuid: {}", categoryUuid);
		Category category = categoryDao.getCategoryByUuid(categoryUuid);
		category.setCoverImage(uploadFile);
		categoryDao.updateCategory(category);

	}
}
