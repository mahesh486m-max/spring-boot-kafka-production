package com.springbootkafka.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootkafka.service.OrderService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;
	
	public OrderController(OrderService orderService) {
		// TODO Auto-generated constructor stub
		this.orderService=orderService;
	}
	
	@PostMapping
	public CompletableFuture<ResponseEntity<?>> 
	      createOrder( @Valid @RequestBody CreateOrderRequest request){
		
		  return orderService.createOrder(
		            request.customerId(),
		            request.amount()
		    )
				    .<ResponseEntity<?>>handle((result, ex) -> {

				        if (ex != null) {
				            return ResponseEntity
				                    .status(HttpStatus.SERVICE_UNAVAILABLE)
				                    .body("Failed to publish order event: " + ex.getMessage());
				        }

				        return ResponseEntity
				                .status(HttpStatus.ACCEPTED)
				                .body(result.getProducerRecord().value());
				    });
    
	}
	
}
