package com.lcwp.electronic.store.order.dao.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lcwp.electronic.store.common.exception.ResourceNotFoundException;
import com.lcwp.electronic.store.order.dao.OrderDao;
import com.lcwp.electronic.store.order.entity.Order;
import com.lcwp.electronic.store.order.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class OrderDaoImpl implements OrderDao {

	private final OrderRepository orderRepository;

	@Override
	public Order saveOrder(Order order) {
		return orderRepository.save(order);
	}

	@Override
	public Order getOrderByUuid(String orderUuid) {
		return orderRepository.findByUuid(orderUuid)
				.orElseThrow(() -> new ResourceNotFoundException("Order not found with UUID: " + orderUuid));
	}

	@Override
	public void deleteOrder(Order order) {

		orderRepository.delete(order);
	}

	@Override
	public Page<Order> getOrdersOfUser(String userUuid, int pageSize, int pageNumber, String sortBy, String sortDir) {

		Sort sort = (sortDir.equalsIgnoreCase("ASC")) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		if (userUuid != null) {
			return orderRepository.findByUserUuid(userUuid, PageRequest.of(--pageNumber, pageSize, sort));

		} else {
			return orderRepository.findAll(PageRequest.of(--pageNumber, pageSize, sort));
		}
	}

}
