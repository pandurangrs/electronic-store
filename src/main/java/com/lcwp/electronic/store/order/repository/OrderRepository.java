package com.lcwp.electronic.store.order.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwp.electronic.store.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	Optional<Order> findByUuid(String orderUuid);

	Page<Order> findByUserUuid(String userUuid, Pageable pageable);

}
