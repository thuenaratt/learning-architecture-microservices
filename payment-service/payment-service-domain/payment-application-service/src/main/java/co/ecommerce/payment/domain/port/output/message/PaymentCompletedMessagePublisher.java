package co.ecommerce.payment.domain.port.output.message;

import co.ecommerce.order.domain.event.publisher.DomainEventPublisher;
import co.ecommerce.payment.domain.event.PaymentCompletedEvent;

public interface PaymentCompletedMessagePublisher extends DomainEventPublisher<PaymentCompletedEvent> {
}
