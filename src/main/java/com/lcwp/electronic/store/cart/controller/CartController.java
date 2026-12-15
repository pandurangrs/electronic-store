package com.lcwp.electronic.store.cart.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lcwp.electronic.store.cart.dto.AddItemToCartRequest;
import com.lcwp.electronic.store.cart.model.CartModel;
import com.lcwp.electronic.store.cart.service.CartService;
import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.util.ApiResponseMessage;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(UrlMapping.BASE_URL)
@RequiredArgsConstructor
public class CartController {

	private final CartService cartService;

	// add item to cart
	@PostMapping(UrlMapping.ADD_ITEM_TO_CART)
	public ResponseEntity<CartModel> addItemToCart(@RequestParam String userUuid,
			@RequestBody AddItemToCartRequest addItemToCartRequest) {
		CartModel cartModel = cartService.addItemToCart(userUuid, addItemToCartRequest);
		return new ResponseEntity<>(cartModel, HttpStatus.OK);
	}

	@DeleteMapping(UrlMapping.REMOVE_ITEM_FROM_CART)
	public ResponseEntity<ApiResponseMessage> removeItemFromCart(@RequestParam String userUuid,
			@RequestParam String cartItemUuid) {
		cartService.removeItemFromCart(userUuid, cartItemUuid);

		ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder().message("Item is removed!").success(true)
				.status(HttpStatus.OK).build();
		return new ResponseEntity<>(apiResponseMessage, HttpStatus.OK);
	}

	@DeleteMapping(UrlMapping.CLEAR_CART)
	public ResponseEntity<ApiResponseMessage> clearCart(@RequestParam String userUuid) {
		cartService.clearCart(userUuid);
		ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder().message("Cart is Empty Successfully.")
				.success(true).status(HttpStatus.OK).build();
		return new ResponseEntity<>(apiResponseMessage, HttpStatus.OK);
	}

	@GetMapping(UrlMapping.CART)
	public ResponseEntity<CartModel> getCartByUser(@RequestParam String userUuid) {
		CartModel cartModel = cartService.getCartByUser(userUuid);
		return new ResponseEntity<>(cartModel, HttpStatus.OK);
	}

}
