package co.ecommerce.payment.domain.port.output;

import co.ecommerce.order.domain.valueobject.CustomerId;
import co.ecommerce.payment.domain.entity.CreditHistory;

import java.util.List;
import java.util.Optional;

public interface CreditHistoryRepository {
    CreditHistory save(CreditHistory creditHistory);

    Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId);
}
