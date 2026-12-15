package com.lcwp.electronic.store.order.dao;

import org.springframework.data.domain.Page;

import com.lcwp.electronic.store.order.entity.Order;

public interface OrderDao {

	Order saveOrder(Order order);

	Order getOrderByUuid(String orderUuid);

	void deleteOrder(Order order);

	Page<Order> getOrdersOfUser(String userUuid, int pageSize, int pageNumber, String sortBy, String sortDir);

}
