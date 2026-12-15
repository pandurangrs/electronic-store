package com.lcwp.electronic.store.order.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.util.PageableResponse;
import com.lcwp.electronic.store.order.dto.CreateOrderRequestDto;
import com.lcwp.electronic.store.order.model.OrderModel;
import com.lcwp.electronic.store.order.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(UrlMapping.BASE_URL)
@RequiredArgsConstructor
public class OrderController {

	private final OrderService orderService;

	@PostMapping(UrlMapping.ORDER)
	public ResponseEntity<OrderModel> createOrder(@RequestBody CreateOrderRequestDto createOrderRequestDto) {
		OrderModel orderModel = orderService.createOrder(createOrderRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(orderModel);
	}

	@DeleteMapping(UrlMapping.ORDER_UUID)
	public ResponseEntity<String> removeOrder(@PathVariable String orderUuid) {
		orderService.removeOrder(orderUuid);
		return new ResponseEntity<>("Order removed successfully", HttpStatus.OK);
	}

	@GetMapping(UrlMapping.ORDER_LIST)
	public ResponseEntity<PageableResponse<OrderModel>> getOrdersOfUser(@RequestParam String userUuid,
			@RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "0") int pageNumber,
			@RequestParam(defaultValue = "createdAt") String sortBy,
			@RequestParam(defaultValue = "desc") String sortDir) {
		PageableResponse<OrderModel> orders = orderService.getOrdersOfUser(userUuid, pageSize, pageNumber, sortBy,
				sortDir);
		return ResponseEntity.ok(orders);
	}

	@GetMapping(UrlMapping.ORDER)
	public ResponseEntity<PageableResponse<OrderModel>> getOrders(@RequestParam(defaultValue = "10") int pageSize,
			@RequestParam(defaultValue = "0") int pageNumber, @RequestParam(defaultValue = "createdAt") String sortBy,
			@RequestParam(defaultValue = "desc") String sortDir) {
		PageableResponse<OrderModel> orders = orderService.getOrders(pageSize, pageNumber, sortBy, sortDir);
		return ResponseEntity.ok(orders);
	}

}
