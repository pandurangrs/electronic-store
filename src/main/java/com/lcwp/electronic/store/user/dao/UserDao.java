package com.lcwp.electronic.store.user.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.lcwp.electronic.store.user.entity.User;

public interface UserDao {

	User createUser(User user);

	User getUserByUuid(String uuid);

	void deleteUser(User user);

	User getUserByEmail(String email);

	User updateUser(User user);

	Page<User> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir);

	List<User> searchUser(String keyword);

	Optional<User> getTheUserByEmail(String email);

}
