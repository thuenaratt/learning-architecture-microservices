package co.ecommerce.order.domain.dto;

import co.ecommerce.order.domain.valueobject.OrderId;

import java.util.UUID;

public record CreateOrderResult(
        UUID orderId
) {
}
