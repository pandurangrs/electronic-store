package com.lcwp.electronic.store.common.constant;

public class UrlMapping {

	private UrlMapping() {
	}

	public static final String BASE_URL = "/api/v1/";
	
	
	public static final String LOGIN="login";

	// User
	public static final String USER = "users";
	public static final String USER_UUID = USER + "/{userUuid}";
	public static final String GET_USER_BY_EMAIL = "get-user-by-email";
	public static final String GET_SEARCH_USER_BY_KEYWORD = "get-user-by-keyword";
	public static final String UPLOAD_USER_IMAGE = "user/image/upload/{userUuid}";
	public static final String SERVE_USER_IMAGE = "user/image/{userUuid}";
	

	// Category
	public static final String CATEGORY = "categories";
	public static final String CATEGORY_UUID = CATEGORY + "/{categoryUuid}";
	public static final String UPLOAD_CATEGORY_IMAGE = "category/image/upload/{categoryUuid}";
	public static final String SERVE_CATEGORY_IMAGE = "category/image/{categoryUuid}";
	public static final String CREATE_PRODUCT_WITH_CATEGORY = CATEGORY + "/{categoryUuid}/create/products";
	public static final String UPDATE_CATEGORY_WITH_PRODUCT = CATEGORY + "/{categoryUuid}/update/{productUuid}";
	public static final String GET_PRODUCTS_USING_CATEGORY_UUID = CATEGORY + "/{categoryUuid}/get/products";

	// Product
	public static final String PRODUCT = "products";
	public static final String PRODUCT_UUID = PRODUCT + "/{productUuid}";
	public static final String GET_LIVE_PRODUCT = "get-live-products";
	public static final String UPLOAD_PRODUCT_IMAGE = "product/image/upload/{productUuid}";
	public static final String SERVE_PRODUCT_IMAGE = "product/image/{productUuid}";

	// cart
	public static final String CART = "carts";
	public static final String CART_UUID = CART + "/{cartUuid}";
	public static final String ADD_ITEM_TO_CART = CART + "/add-item-to-cart";
	public static final String REMOVE_ITEM_FROM_CART = CART + "/remove-item-from-cart";
	public static final String CLEAR_CART = CART + "/clear-cart";
	
	//orders
	public static final String ORDER = "orders";
	public static final String ORDER_UUID = ORDER + "/{orderUuid}";
	public static final String ORDER_LIST = "get-orders";
	

}
