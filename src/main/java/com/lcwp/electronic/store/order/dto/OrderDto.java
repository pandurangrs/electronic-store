package com.lcwp.electronic.store.order.dto;

import java.util.Date;
import java.util.List;

import com.lcwp.electronic.store.order.constant.PaymentStatus;
import com.lcwp.electronic.store.order.constant.Status;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
	private String uuid;

	private Status status = Status.PENDING;

	// NOT-PAID PAID
	// ENUM
	// boolean =>false-NOT_PAID true ->PAID
	private PaymentStatus paymentStatus = PaymentStatus.NOT_PAID;

	private String billingAddress;

	private String billingPhone;
	
	private String billingName;

	private Date orderedDate;

	private Date deliveryDate;

	private String userUuid;

	private List<OrderItemDto> orderItems;
}
