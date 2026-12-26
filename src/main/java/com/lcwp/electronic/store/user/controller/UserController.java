package com.lcwp.electronic.store.user.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.service.FileService;
import com.lcwp.electronic.store.common.util.ApiResponseMessage;
import com.lcwp.electronic.store.common.util.ImageResponse;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.user.dto.UserDto;
import com.lcwp.electronic.store.user.model.UserModel;
import com.lcwp.electronic.store.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(UrlMapping.BASE_URL)
@Slf4j
@RequiredArgsConstructor
//@CrossOrigin(origins = "http://localhost:4200",
//allowedHeaders = "Authorization",
//methods = {RequestMethod.GET,RequestMethod.POST},
//maxAge = 3600)
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private FileService fileService;

	@Value("${user.profile.image.path}")
	private String imageUploadPath;

	@PostMapping(UrlMapping.USER)
	public ResponseEntity<UserModel> createUser(@Valid @RequestBody UserDto userDto) {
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
	@PreAuthorize("ADMIN")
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
	public ResponseEntity<PageableResponse<UserModel>> getAllUser(
			@RequestParam(defaultValue = "0", required = false) int pageNumber,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(defaultValue = "name", required = false) String sortBy,
			@RequestParam(defaultValue = "asc", required = false) String sortDir) {
		PageableResponse<UserModel> userModels = userService.getAllUsers(pageNumber, pageSize, sortBy, sortDir);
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

	// Upload user image
	@PostMapping(UrlMapping.UPLOAD_USER_IMAGE)
	public ResponseEntity<ImageResponse> uploadUserImage(@RequestParam("userImage") MultipartFile image,
			@PathVariable String userUuid) throws IOException {
		String uploadFile = fileService.uploadFile(image, imageUploadPath);

		userService.updateUserImage(userUuid, uploadFile);
		
		ImageResponse imageResponse = ImageResponse.builder().imageName(uploadFile).path(imageUploadPath)
				.message("User Image Uploaded Successfully.").success(true).status(HttpStatus.CREATED).build();
		
		
		return new ResponseEntity<>(imageResponse, HttpStatus.CREATED);

	}
	
	//serve user image
	@GetMapping(UrlMapping.SERVE_USER_IMAGE)
	public ResponseEntity<Byte[]> serveUserImage(@PathVariable String userUuid,HttpServletResponse response) throws IOException{
		
		UserModel userModel=userService.getUserByUuid(userUuid);
		
		log.info("User Image Name : {}",userModel.getImageUrl());
		
		InputStream resource = fileService.getResource(imageUploadPath, userModel.getImageUrl());
		
		StreamUtils.copy(resource, response.getOutputStream());
		
		return new ResponseEntity<>(HttpStatus.OK);
		
	}

}
