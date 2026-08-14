package com.lcwp.electronic.store.common.constant;

public class UrlMapping {

	private UrlMapping() {
	}

	public static final String BASE_URL = "/api/v1/";

	// User
	public static final String USER = "users";
	public static final String USER_UUID = USER + "/{userUuid}";
	public static final String GET_USER_BY_EMAIL="get-user-by-email";
	public static final String GET_SEARCH_USER_BY_KEYWORD="get-user-by-keyword";
	public static final String UPLOAD_USER_IMAGE="user/image/upload/{userUuid}";
	public static final String SERVE_USER_IMAGE="user/image/{userUuid}";
	
	//Category
	public static final String CATEGORY = "categories";
	public static final String CATEGORY_UUID = CATEGORY + "/{categoryUuid}";
	public static final String UPLOAD_CATEGORY_IMAGE="category/image/upload/{categoryUuid}";
	public static final String SERVE_CATEGORY_IMAGE="category/image/{categoryUuid}";

}
