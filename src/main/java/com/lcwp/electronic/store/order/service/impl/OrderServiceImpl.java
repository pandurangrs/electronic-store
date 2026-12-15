package com.lcwp.electronic.store.order.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.lcwp.electronic.store.cart.dao.CartDao;
import com.lcwp.electronic.store.cart.entity.Cart;
import com.lcwp.electronic.store.cart.entity.CartItem;
import com.lcwp.electronic.store.common.exception.BadApiRequest;
import com.lcwp.electronic.store.common.helper.Helper;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.common.util.UuidUtil;
import com.lcwp.electronic.store.order.dao.OrderDao;
import com.lcwp.electronic.store.order.dto.CreateOrderRequestDto;
import com.lcwp.electronic.store.order.entity.Order;
import com.lcwp.electronic.store.order.entity.OrderItem;
import com.lcwp.electronic.store.order.model.OrderModel;
import com.lcwp.electronic.store.order.service.OrderService;
import com.lcwp.electronic.store.user.dao.UserDao;
import com.lcwp.electronic.store.user.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final UserDao userDao;

	private final OrderDao orderDao;

	private final CartDao cartDao;

	private final Mapper mapper;

	@Override
	public OrderModel createOrder(CreateOrderRequestDto createOrderRequestDto) {

		User user = userDao.getUserByUuid(createOrderRequestDto.getUserUuid());

		Cart cart = cartDao.getcartByUuid(createOrderRequestDto.getCartUuid());

		List<CartItem> cartItems = cart.getCartItems();

		if (cartItems.size() <= 0) {
			throw new BadApiRequest("Cart is empty, please add items to cart before placing an order");
		}

		// other check

		Order order = new Order();

		order.setUuid(UuidUtil.getUuid());
		order.setStatus(createOrderRequestDto.getStatus());
		order.setPaymentStatus(createOrderRequestDto.getPaymentStatus());
		order.setBillingAddress(createOrderRequestDto.getBillingAddress());
		order.setBillingPhone(createOrderRequestDto.getBillingPhone());
		order.setOrderedDate(new Date());
		order.setUser(user);

		AtomicReference<BigDecimal> totalPrice = new AtomicReference<>(BigDecimal.ZERO);
		List<OrderItem> orderItems = cartItems.stream().map(cartItem -> {
			OrderItem orderItem = new OrderItem();
			orderItem.setUuid(UuidUtil.getUuid());
			orderItem.setProduct(cartItem.getProduct());
			orderItem.setQuantity(cartItem.getQuantity());
			orderItem.setTotalPrice(cartItem.getTotalPrice());
			totalPrice.set(null != totalPrice.get() ? totalPrice.get().add(cartItem.getTotalPrice())
					: cartItem.getTotalPrice());
			return orderItem;
		}).toList();
		order.setOrderItems(orderItems);
		order.setBillingAmount(totalPrice.get());

		cart.getCartItems().clear();
		cartDao.saveCart(cart);
		order = orderDao.saveOrder(order);
		return mapper.map(order, OrderModel.class);
	}

	@Override
	public void removeOrder(String orderUuid) {

		// check if order exists
		Order order = orderDao.getOrderByUuid(orderUuid);
		orderDao.deleteOrder(order);
	}

	@Override
	public PageableResponse<OrderModel> getOrdersOfUser(String userUuid, int pageSize, int pageNumber, String sortBy,
			String sortDir) {

		Page<Order> orders = orderDao.getOrdersOfUser(userUuid, pageSize, pageNumber, sortBy, sortDir);

		PageableResponse<OrderModel> pageableResponse = Helper.getPageableResponse(orders, OrderModel.class);

		return pageableResponse;
	}

	@Override
	public PageableResponse<OrderModel> getOrders(int pageSize, int pageNumber, String sortBy, String sortDir) {

		Page<Order> orders = orderDao.getOrdersOfUser(null, pageSize, pageNumber, sortBy, sortDir);

		PageableResponse<OrderModel> pageableResponse = Helper.getPageableResponse(orders, OrderModel.class);
		return pageableResponse;
	}

}
