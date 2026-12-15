package com.lcwp.electronic.store.cart.dao.impl;

import org.springframework.stereotype.Repository;

import com.lcwp.electronic.store.cart.dao.CartDao;
import com.lcwp.electronic.store.cart.entity.Cart;
import com.lcwp.electronic.store.cart.entity.CartItem;
import com.lcwp.electronic.store.cart.repository.CartItemRepository;
import com.lcwp.electronic.store.cart.repository.CartRepository;
import com.lcwp.electronic.store.category.repository.CategoryRepository;
import com.lcwp.electronic.store.common.exception.ResourceNotFoundException;
import com.lcwp.electronic.store.user.entity.User;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CartDaoImpl implements CartDao {

	private final CategoryRepository categoryRepository;

	private final CartItemRepository cartItemRepository;

	private final CartRepository cartRepository;

	@Override
	public Cart getCart(User user) {
		return cartRepository.findByUser(user).get();
	}

	@Override
	public Cart saveCart(Cart cart) {
		return cartRepository.save(cart);
	}

	@Override
	public CartItem getCartItem(String userUuid, String cartItemUuid) {
		return cartItemRepository.findByUuid(cartItemUuid)
				.orElseThrow(() -> new ResourceNotFoundException("Cart item not found !!"));
	}

	@Override
	public void deleteCartItem(CartItem cartItem) {
		cartItemRepository.delete(cartItem);
	}

	@Override
	public Cart getcartByUuid(String cartUuid) {
		return cartRepository.findByUuid(cartUuid)
				.orElseThrow(() -> new ResourceNotFoundException("Cart not found !!"));
	}

}
