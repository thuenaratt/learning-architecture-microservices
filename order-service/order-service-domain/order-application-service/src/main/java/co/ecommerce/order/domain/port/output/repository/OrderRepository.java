package co.ecommerce.order.domain.port.output.repository;

import co.ecommerce.order.domain.valueobject.OrderId;
import co.ecommerce.order.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);

    Optional<Order> findById(OrderId orderId);
}
