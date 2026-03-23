package com.lcwp.electronic.store.user.dao.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.lcwp.electronic.store.user.dao.UserDao;
import com.lcwp.electronic.store.user.entity.User;
import com.lcwp.electronic.store.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserDaoImpl implements UserDao {

	private final UserRepository userRepository;

	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User getUserByUuid(String uuid) {
		return userRepository.findByUuid(uuid)
				.orElseThrow(() -> new RuntimeException("User not found this uuid : " + uuid));

	}

	@Override
	public void deleteUser(User user) {
		userRepository.delete(user);

	}

	@Override
	public User getUserByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("User not found by this email : " + email));
	}

	@Override
	public User updateUser(User user) {

		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public List<User> searchUser(String keyword) {
		return userRepository.findByNameContaining(keyword);
	}

}
