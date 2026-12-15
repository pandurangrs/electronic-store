package com.lcwp.electronic.store.order.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDto {
	private String uuid;

	private String productUuid;

	private BigDecimal quantity;

	private BigDecimal totalPrice;
}
