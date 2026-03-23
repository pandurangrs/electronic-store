package com.lcwp.electronic.store.user.dao;

import java.util.List;

import com.lcwp.electronic.store.user.entity.User;

public interface UserDao {

	User createUser(User user);

	User getUserByUuid(String uuid);

	void deleteUser(User user);

	User getUserByEmail(String email);

	User updateUser(User user);

	List<User> getAllUsers();

	List<User> searchUser(String keyword);

}
