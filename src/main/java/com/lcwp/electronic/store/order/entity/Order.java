package com.lcwp.electronic.store.order.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.lcwp.electronic.store.common.util.Audit;
import com.lcwp.electronic.store.order.constant.PaymentStatus;
import com.lcwp.electronic.store.order.constant.Status;
import com.lcwp.electronic.store.user.entity.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Order extends Audit {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String uuid;

	@Enumerated(EnumType.STRING)
	private Status status;

	// NOT-PAID PAID
	// ENUM
	// boolean =>false-NOT_PAID true ->PAID
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;

	private BigDecimal billingAmount;

	private String billingAddress;

	private String billingPhone;

	private Date orderedDate;

	private Date deliveryDate;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_id")
	private User user;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "order_id")
	private List<OrderItem> orderItems;
}
