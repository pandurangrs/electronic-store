package com.lcwp.electronic.store.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwp.electronic.store.order.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{

}
