package co.ecommerce.payment.domain.port.output;

import co.ecommerce.payment.domain.entity.Payment;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {

  Payment save(Payment payment);

  Optional<Payment> findByOrderId(UUID orderId);

}
