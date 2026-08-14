package com.lcwp.electronic.store.user.service;

import java.util.List;

import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.user.dto.UserDto;
import com.lcwp.electronic.store.user.model.UserModel;

public interface UserService {

	// create
	UserModel createUser(UserDto userDto);

	// update
	UserModel updateUser(String uuid, UserDto userDto);

	// delete
	void deleteUser(String uuid);

	// get single user by id
	UserModel getUserByUuid(String uuid);

	// get all users
	PageableResponse<UserModel> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir);

	// get user by email
	UserModel getUserByEmail(String email);

	// search user
	List<UserModel> searchUser(String keyword);

	// update user image
	void updateUserImage(String userUuid, String uploadFile);

	// ohter user related operations

}
