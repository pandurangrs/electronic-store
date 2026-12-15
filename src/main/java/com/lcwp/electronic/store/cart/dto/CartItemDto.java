package com.lcwp.electronic.store.cart.dto;

import java.math.BigDecimal;

import com.lcwp.electronic.store.product.dto.ProductDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDto {
	private String uuid;

	private ProductDto product;

	private BigDecimal quantity;

	private BigDecimal totalPrice;
}
