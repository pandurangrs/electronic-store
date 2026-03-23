package com.lcwp.electronic.store.user.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.util.ApiResponseMessage;
import com.lcwp.electronic.store.user.dto.UserDto;
import com.lcwp.electronic.store.user.model.UserModel;
import com.lcwp.electronic.store.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(UrlMapping.BASE_URL)
@Slf4j
@RequiredArgsConstructor
public class UserController {

	private UserService userService;

	@PostMapping(UrlMapping.USER)
	public ResponseEntity<UserModel> createUser(@RequestBody UserDto userDto) {
		log.info("Creating new user");
		UserModel usermodel = userService.createUser(userDto);
		return new ResponseEntity<>(usermodel, HttpStatus.CREATED);
	}

	// update
	@PutMapping(UrlMapping.USER_UUID)
	public ResponseEntity<UserModel> updateUser(@PathVariable String userUuid, @RequestBody UserDto userDto) {
		UserModel userModel = userService.updateUser(userUuid, userDto);
		return new ResponseEntity<>(userModel, HttpStatus.OK);
	}

	// delete
	@DeleteMapping(UrlMapping.USER_UUID)
	public ResponseEntity<ApiResponseMessage> deleteUser(@PathVariable String userUuid) {
		userService.deleteUser(userUuid);

		ApiResponseMessage messages = ApiResponseMessage.builder().message("Used Deleted Successfully.").success(true)
				.status(HttpStatus.OK).build();

		return new ResponseEntity<>(messages, HttpStatus.OK);
	}

	// get single user by id
	@GetMapping(UrlMapping.USER_UUID)
	public ResponseEntity<UserModel> getUserById(@PathVariable String userUuid) {
		UserModel userModel = userService.getUserByUuid(userUuid);

		return new ResponseEntity<>(userModel, HttpStatus.OK);
	}

	// get all users

	@GetMapping(UrlMapping.USER)
	public ResponseEntity<List<UserModel>> getAllUser() {
		List<UserModel> userModels = userService.getAllUsers();
		return new ResponseEntity<>(userModels, HttpStatus.OK);
	}

	// get user by email
	@GetMapping(UrlMapping.GET_USER_BY_EMAIL)
	public ResponseEntity<UserModel> getUserByEmail(@RequestParam String email) {
		UserModel userModel = userService.getUserByEmail(email);
		return new ResponseEntity<>(userModel, HttpStatus.OK);
	}

	// search user
	@GetMapping(UrlMapping.GET_SEARCH_USER_BY_KEYWORD)
	public ResponseEntity<List<UserModel>> searchUser(@RequestParam String keyword) {
		List<UserModel> userModels = userService.searchUser(keyword);
		return new ResponseEntity<>(userModels, HttpStatus.OK);

	}

}
