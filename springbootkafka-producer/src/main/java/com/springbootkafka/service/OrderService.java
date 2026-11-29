package com.springbootkafka.service;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.springbootkafka.event.OrderCreatedEvent;
import com.springbootkafka.event.OrderProducer;

@Service
public class OrderService {

	private final OrderProducer orderProducer;
	
	public OrderService(OrderProducer producer) {
		// TODO Auto-generated constructor stub
		this.orderProducer=producer;
	}
	
	public CompletableFuture<SendResult<String, OrderCreatedEvent>> 
				createOrder(String customerId, java.math.BigDecimal amount) {
		
		 String orderId = UUID.randomUUID().toString();
	        String eventId = UUID.randomUUID().toString();

	        OrderCreatedEvent event = new OrderCreatedEvent(
	                eventId,
	                orderId,
	                customerId,
	                amount,
	                Instant.now()
	        );

	        return orderProducer.sendOrderEvent(event);
		
	}
	
}
