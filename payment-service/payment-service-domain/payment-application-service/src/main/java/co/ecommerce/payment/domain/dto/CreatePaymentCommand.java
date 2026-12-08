package co.ecommerce.payment.domain.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record CreatePaymentCommand(
        UUID payment,
        UUID orderId,
        UUID customerId,
        BigDecimal price

) {

}
