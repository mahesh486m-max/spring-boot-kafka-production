package com.springbootkafka.event;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
@Service
public class OrderProducer {
	
	
	  private static final String TOPIC = "orders.created";

	    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

	    public OrderProducer(
	            KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
	        this.kafkaTemplate = kafkaTemplate;
	    
	   }
	    
	    public CompletableFuture<SendResult<String, OrderCreatedEvent>>  sendOrderEvent(OrderCreatedEvent order){
	    	return kafkaTemplate.send(TOPIC,order.orderId(),order);
	    }
	    
}
