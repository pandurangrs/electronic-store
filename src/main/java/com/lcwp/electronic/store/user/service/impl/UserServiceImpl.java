package com.lcwp.electronic.store.user.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.util.UuidUtil;
import com.lcwp.electronic.store.user.dao.UserDao;
import com.lcwp.electronic.store.user.dto.UserDto;
import com.lcwp.electronic.store.user.entity.User;
import com.lcwp.electronic.store.user.model.UserModel;
import com.lcwp.electronic.store.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

	private final UserDao userDao;

	private final Mapper mapper;

	@Override
	public UserModel createUser(UserDto userDto) {
		log.info("Creating user with email: {}", userDto.getEmail());

		if (userDto.getName() == null || userDto.getEmail() == null || userDto.getPassword() == null) {
			throw new IllegalArgumentException("Name, email and password are required");
		}

		User user = mapper.map(userDto, User.class);
		user.setUuid(UuidUtil.getUuid());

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
		user.setImageUrl(userDto.getImageUrl());
		user.setName(userDto.getName());
//		user.setPassword(userDto.getPassword());

		return mapper.map(userDao.updateUser(user), UserModel.class);
	}

	@Override
	public void deleteUser(String uuid) {
		User user = userDao.getUserByUuid(uuid);
		userDao.deleteUser(user);
	}

	@Override
	public UserModel getUserByUuid(String uuid) {
		User user = userDao.getUserByUuid(uuid);
		return mapper.map(user, UserModel.class);
	}

	@Override
	public List<UserModel> getAllUsers() {

		List<User> users = userDao.getAllUsers();

		return mapper.mapList(users, UserModel.class);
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

}
