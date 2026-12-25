package com.lcwp.electronic.store.user.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwp.electronic.store.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUuid(String uuid);

	Optional<User> findByEmail(String email);

	List<User> findByNameContaining(String keyword);

//	Optional<User> findByEmailOptional(String email);

}
