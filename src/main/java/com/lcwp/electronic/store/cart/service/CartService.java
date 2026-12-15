package com.lcwp.electronic.store.cart.service;

import com.lcwp.electronic.store.cart.dto.AddItemToCartRequest;
import com.lcwp.electronic.store.cart.model.CartModel;

public interface CartService {

	// add items to cart

	// case1 :cart for user not available : we will create the cart and add then add
	// the item
	// case2 : cart available add the items to cart

	CartModel addItemToCart(String userUuid, AddItemToCartRequest addItemToCartRequest);

	// remove item from cart
	void removeItemFromCart(String userUuid, String cartItemUuid);

	// remove all Items from cart
	void clearCart(String userUuid);
	
	//get cart items from user
	CartModel getCartByUser(String userUuid);
}
