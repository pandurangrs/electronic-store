package com.lcwp.electronic.store.order.service;

import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.order.dto.CreateOrderRequestDto;
import com.lcwp.electronic.store.order.model.OrderModel;

public interface OrderService {

	// create order
	OrderModel createOrder(CreateOrderRequestDto createOrderRequestDto);

	// remove order
	void removeOrder(String orderUuid);

	// get order of user
	PageableResponse<OrderModel> getOrdersOfUser(String userUuid, int pageSize, int pageNumber, String sortBy,
			String sortDir);

	// get orders
	PageableResponse<OrderModel> getOrders(int pageSize, int pageNumber, String sortBy, String sortDir);

	// other methods(logic) related to order
}
