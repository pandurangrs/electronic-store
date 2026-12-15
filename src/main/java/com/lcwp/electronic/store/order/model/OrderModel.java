package com.lcwp.electronic.store.order.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.lcwp.electronic.store.order.constant.PaymentStatus;
import com.lcwp.electronic.store.order.constant.Status;
import com.lcwp.electronic.store.user.entity.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderModel {

	private String uuid;

	private Status status;

	private PaymentStatus paymentStatus;

	private BigDecimal billingAmount;

	private String billingAddress;

	private String billingPhone;

	private Date orderedDate;

	private Date deliveryDate;

	private User user;

	private List<OrderItemModel> orderItems;
}
