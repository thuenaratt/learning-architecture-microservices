package co.ecommerce.order.domain.port.output.repository;

import co.ecommerce.order.domain.entity.Order;

public interface OrderRepository {
    Order saveOrder(Order order);
}