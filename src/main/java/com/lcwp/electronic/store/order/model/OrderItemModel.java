package com.lcwp.electronic.store.order.model;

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
public class OrderItemModel {
	private String uuid;

	private ProductModel product;

	private BigDecimal quantity;

	private BigDecimal totalPrice;
}
