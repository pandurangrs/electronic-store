package com.lcwp.electronic.store.cart.dao;

import com.lcwp.electronic.store.cart.entity.Cart;
import com.lcwp.electronic.store.cart.entity.CartItem;
import com.lcwp.electronic.store.user.entity.User;

public interface CartDao {

	Cart getCart(User user);

	Cart saveCart(Cart cart);

	CartItem getCartItem(String userUuid, String cartItemUuid);

	void deleteCartItem(CartItem cartItem);
	
	Cart getcartByUuid(String cartUuid);

}
