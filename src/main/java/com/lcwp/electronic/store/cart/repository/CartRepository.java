package com.lcwp.electronic.store.cart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwp.electronic.store.cart.entity.Cart;
import com.lcwp.electronic.store.user.entity.User;

public interface CartRepository extends JpaRepository<Cart, Long>{

	Optional<Cart> findByUser(User user);

	Optional<Cart> findByUuid(String cartUuid);

}
