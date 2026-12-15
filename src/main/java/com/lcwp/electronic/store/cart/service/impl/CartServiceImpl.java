package com.lcwp.electronic.store.cart.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lcwp.electronic.store.cart.dao.CartDao;
import com.lcwp.electronic.store.cart.dto.AddItemToCartRequest;
import com.lcwp.electronic.store.cart.entity.Cart;
import com.lcwp.electronic.store.cart.entity.CartItem;
import com.lcwp.electronic.store.cart.model.CartModel;
import com.lcwp.electronic.store.cart.service.CartService;
import com.lcwp.electronic.store.common.exception.BadApiRequest;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.util.UuidUtil;
import com.lcwp.electronic.store.product.dao.ProductDao;
import com.lcwp.electronic.store.product.entity.Product;
import com.lcwp.electronic.store.user.dao.UserDao;
import com.lcwp.electronic.store.user.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

	private final CartDao cartDao;

	private final ProductDao productDao;

	private final UserDao userDao;

	private final Mapper mapper;

	@Override
	public CartModel addItemToCart(String userUuid, AddItemToCartRequest addItemToCartRequest) {

		String productUuid = addItemToCartRequest.getProductUuid();
		BigDecimal quantity = addItemToCartRequest.getQuantity();

		if (quantity.compareTo(BigDecimal.ZERO) <= 0) {
			throw new BadApiRequest("Requested quantity is not valid !!");
		}

		// fetch the product from database
		Product product = productDao.getProduct(productUuid);

		// fetch the user from database
		User user = userDao.getUserByUuid(userUuid);

		Cart cart = null;

		try {
			cart = cartDao.getCart(user);
		} catch (NoSuchElementException e) {

			cart = new Cart();
			cart.setUuid(UuidUtil.getUuid());
			cart.setCreatedAt(new Date());
		}

		// Perform cart operation
		// if carts items already present then update
		AtomicReference<Boolean> updated = new AtomicReference<>(false);
		List<CartItem> cartItems = cart.getCartItems();

		List<CartItem> updatedItems = cartItems.stream().map(item -> {

			if (item.getProduct().getUuid().equals(productUuid)) {
				// item already present in cart
				item.setQuantity(quantity);
				item.setTotalPrice(quantity.multiply(product.getDiscountedPrice()));
				updated.set(true);
			}

			return item;
		}).collect(Collectors.toList());

		cart.setCartItems(updatedItems);

		if (!updated.get()) {
			CartItem cartItem = CartItem.builder().uuid(UuidUtil.getUuid()).quantity(quantity).product(product)
					.totalPrice(quantity.multiply(product.getPrice())).build();

			cart.getCartItems().add(cartItem);

		}
		cart.setUser(user);
		Cart updateCart = cartDao.saveCart(cart);
		return mapper.map(updateCart, CartModel.class);
	}

	@Override
	public void removeItemFromCart(String userUuid, String cartItemUuid) {

		CartItem cartItem = cartDao.getCartItem(userUuid, cartItemUuid);

		cartItem.setProduct(null);
		cartDao.deleteCartItem(cartItem);
	}

	@Override
	public void clearCart(String userUuid) {

		// fetch the user from database
		User user = userDao.getUserByUuid(userUuid);

		Cart cart = cartDao.getCart(user);

		cart.getCartItems().clear();
		cartDao.saveCart(cart);

	}

	@Override
	public CartModel getCartByUser(String userUuid) {
		// fetch the user from database
		User user = userDao.getUserByUuid(userUuid);
		Cart cart = cartDao.getCart(user);
		return mapper.map(cart, CartModel.class);

	}

}
