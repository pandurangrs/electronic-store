package com.lcwp.electronic.store.order.dto;

import com.lcwp.electronic.store.order.constant.PaymentStatus;
import com.lcwp.electronic.store.order.constant.Status;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequestDto {

	
	private String userUuid;
	private String cartUuid;
	
	private Status status = Status.PENDING;

	private PaymentStatus paymentStatus = PaymentStatus.NOT_PAID;

	private String billingAddress;

	private String billingPhone;
	
	private String billingName;


}
