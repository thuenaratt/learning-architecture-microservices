package co.ecommerce.order.messaging;

import co.ecommerce.order.domain.event.OrderCreatedEvent;
import co.ecommerce.order.domain.port.output.Publisher.OrderCreatedMessagePublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreatedMessagePublisher {
    @Override
    public void publish(OrderCreatedEvent domainEvent) {
        log.info("Order created event published: {}", domainEvent);
    }
}
