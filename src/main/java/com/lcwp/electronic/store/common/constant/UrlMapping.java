package com.lcwp.electronic.store.common.constant;

public class UrlMapping {

	private UrlMapping() {
	}

	public static final String BASE_URL = "api/v1/";

	// User
	public static final String USER = "users";
	public static final String USER_UUID = USER + "/{userUuid}";
	public static final String GET_USER_BY_EMAIL="get-user-by-email";
	public static final String GET_SEARCH_USER_BY_KEYWORD="get-user-by-keyword";

}
