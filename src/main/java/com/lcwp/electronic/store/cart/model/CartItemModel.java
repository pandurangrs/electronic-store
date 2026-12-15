package com.lcwp.electronic.store.cart.model;

import java.math.BigDecimal;

import com.lcwp.electronic.store.product.model.ProductModel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartItemModel {
	private String uuid;

	private ProductModel product;

	private BigDecimal quantity;

	private BigDecimal totalPrice;
}
