package co.ecommerce.order.domain.port.output.Publisher;

import co.ecommerce.order.domain.event.OrderCreatedEvent;
import co.ecommerce.order.domain.event.publisher.DomainEventPublisher;

public interface OrderCreatedMessagePublisher extends DomainEventPublisher<OrderCreatedEvent> {

}
