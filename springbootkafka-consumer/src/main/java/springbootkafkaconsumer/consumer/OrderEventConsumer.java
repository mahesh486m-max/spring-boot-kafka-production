package springbootkafkaconsumer.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import springbootkafkaconsumer.event.OrderCreatedEvent;



@Service
public class OrderEventConsumer {

    @KafkaListener(
        topics = "orders.created",
        groupId = "notification-group"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("========== ORDER RECEIVED ==========");

        System.out.println("Event ID    : " + event.eventId());
        System.out.println("Order ID    : " + event.orderId());
        System.out.println("Customer ID : " + event.customerId());
        System.out.println("Amount      : " + event.amount());
        System.out.println("Created At  : " + event.createdAt());

        System.out.println("===================================");
    }
}
