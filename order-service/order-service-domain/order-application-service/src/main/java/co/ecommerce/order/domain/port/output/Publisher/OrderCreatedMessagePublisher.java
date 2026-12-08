package co.ecommerce.order.domain.port.output.publisher;

import co.ecommerce.order.domain.event.publisher.DomainEventPublisher;
import co.ecommerce.order.domain.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher
        extends DomainEventPublisher<OrderCreatedEvent> {

}
