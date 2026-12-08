package co.ecommerce.payment.domain.port.output.message;

import co.ecommerce.order.domain.event.publisher.DomainEventPublisher;
import co.ecommerce.payment.domain.event.PaymentFailedEvent;

public interface PaymentFailedMessagePublisher extends DomainEventPublisher<PaymentFailedEvent> {
}
