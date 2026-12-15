package com.lcwp.electronic.store.cart.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.lcwp.electronic.store.user.dto.UserDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartModel {
	private String uuid;

	private Date createdAt;

	private UserDto user;

	private List<CartItemModel> cartItems = new ArrayList<>();
}
