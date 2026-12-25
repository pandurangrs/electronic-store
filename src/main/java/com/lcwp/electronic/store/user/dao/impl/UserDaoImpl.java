package com.lcwp.electronic.store.user.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lcwp.electronic.store.common.exception.ResourceNotFoundException;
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
				.orElseThrow(() -> new ResourceNotFoundException("User not found this uuid : " + uuid));

	}

	@Override
	public void deleteUser(User user) {
		userRepository.delete(user);

	}

	@Override
	public User getUserByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found by this email : " + email));
	}

	@Override
	public User updateUser(User user) {

		return userRepository.save(user);
	}

	@Override
	public Page<User> getAllUsers(int pageNumber, int pageSize, String sortBy, String sortDir) {
		
		Sort sort = (sortBy.equalsIgnoreCase("desc"))?(Sort.by(sortBy).descending()):(Sort.by(sortBy).ascending());
		//PageNumber default start from 0 and pageSize default is 10
		Pageable pageable=PageRequest.of(pageNumber, pageSize,sort);
		return userRepository.findAll(pageable);
	}

	@Override
	public List<User> searchUser(String keyword) {
		return userRepository.findByNameContaining(keyword);
	}

	@Override
	public Optional<User> getTheUserByEmail(String email) {
		return userRepository.findByEmail(email);
	}

}
