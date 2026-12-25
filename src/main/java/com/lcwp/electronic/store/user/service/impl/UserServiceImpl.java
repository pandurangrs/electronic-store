package com.lcwp.electronic.store.user.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lcwp.electronic.store.common.helper.Helper;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.common.util.UuidUtil;
import com.lcwp.electronic.store.user.dao.UserDao;
import com.lcwp.electronic.store.user.dto.UserDto;
import com.lcwp.electronic.store.user.entity.Role;
import com.lcwp.electronic.store.user.entity.User;
import com.lcwp.electronic.store.user.model.UserModel;
import com.lcwp.electronic.store.user.repository.RoleRepository;
import com.lcwp.electronic.store.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

	private final UserDao userDao;

	private final Mapper mapper;

	@Value("${user.profile.image.path}")
	private String imageUploadPath;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private RoleRepository roleRepository;

	Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public UserModel createUser(UserDto userDto) {
		log.info("Creating user with email: {}", userDto.getEmail());

		if (userDto.getName() == null || userDto.getEmail() == null || userDto.getPassword() == null) {
			throw new IllegalArgumentException("Name, email and password are required");
		}

		User user = mapper.map(userDto, User.class);
		user.setUuid(UuidUtil.getUuid());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));

		Role role = roleRepository.findByRoleName("ROLE_NORMAL");

		user.getRoles().add(role);

		user = userDao.createUser(user);
		log.info("user saved Successfully.");
		return mapper.map(user, UserModel.class);
	}

	@Override
	public UserModel updateUser(String uuid, UserDto userDto) {

		User user = userDao.getUserByUuid(uuid);

		user.setAbout(userDto.getAbout());
		user.setEmail(userDto.getEmail());
		user.setGender(userDto.getGender());
//		user.setImageUrl(userDto.getImageUrl());
		user.setName(userDto.getName());
//		user.setPassword(userDto.getPassword());

		return mapper.map(userDao.updateUser(user), UserModel.class);
	}

	@Override
	public void deleteUser(String uuid) {
		User user = userDao.getUserByUuid(uuid);

		
		
		if(user.getImageUrl()!=null) {
			// Delete the user's profile image if it exists
			String fullPath = imageUploadPath + user.getImageUrl();
			try {
				java.nio.file.Path path = Paths.get(fullPath);
				Files.delete(path);
			} catch (NoSuchFileException e) {
				logger.info("File not found: " + fullPath);
				e.printStackTrace();
			} catch (IOException e) {
				logger.error("Error deleting file: " + fullPath, e);
				e.printStackTrace();
			}
		}

	

		userDao.deleteUser(user);
	}

	@Override
	public UserModel getUserByUuid(String uuid) {
		User user = userDao.getUserByUuid(uuid);
		return mapper.map(user, UserModel.class);
	}

	@Override
	public PageableResponse<UserModel> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir) {

		Page<User> page = userDao.getAllUsers(pageNumber, pageSize, sortBy, sortDir);

		PageableResponse<UserModel> response = Helper.getPageableResponse(page, UserModel.class);

		return response;
	}

	@Override
	public UserModel getUserByEmail(String email) {
		User user = userDao.getUserByEmail(email);
		return mapper.map(user, UserModel.class);
	}

	@Override
	public List<UserModel> searchUser(String keyword) {
		List<User> users = userDao.searchUser(keyword);
		return mapper.mapList(users, UserModel.class);
	}

	@Override
	public void updateUserImage(String userUuid, String uploadFile) {
		User user = userDao.getUserByUuid(userUuid);
		user.setImageUrl(uploadFile);
		User updateUser = userDao.updateUser(user);
		log.info("User image updated successfully for user: {}", updateUser.getUuid());

	}

	@Override
	public Optional<User> getTheUserByEmail(String email) {
		return userDao.getTheUserByEmail(email);
	}

}
