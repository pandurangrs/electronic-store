package com.lcwp.electronic.store.product.service;

import java.util.List;

import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.product.dto.ProductDto;
import com.lcwp.electronic.store.product.model.ProductModel;

public interface ProductService {

	// create
	ProductModel createProduct(ProductDto productDto);

	// get all
	PageableResponse<ProductModel> getAll(int pageSize, int pageNumber, String sortBy, String sortDir);

	// get all live
	PageableResponse<ProductModel> getAllLiveProducts(int pageSize, int pageNumber, String sortBy, String sortDir);

	// get using uuid
	ProductModel getProduct(String productUuid);

	// update
	ProductModel updateProduct(ProductDto productDto, String productUuid);

	// delete
	void deleteProduct(String productUuid);

	// search
	List<ProductModel> searchByTitle(String title);

	// update product image
	ProductModel updateProductImage(String productUuid, String uploadFile);

	// crete product with categoryid
	ProductModel createProductWithCategory(ProductDto productDto, String categoryUuid);
	
	//update category with product
	ProductModel updateCategoryWithProduct(String categoryUuid,String productUuid);
	
	
	//get products with categoryuuid
	PageableResponse<ProductModel> getProductsWithCategoryUuid(String categoryUuid,int pageSize, int pageNumber, String sortBy, String sortDir);

	// other

}
