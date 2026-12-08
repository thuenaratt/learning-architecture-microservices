package co.ecommerce.payment.domain;

import co.ecommerce.payment.domain.entity.CreditEntry;
import co.ecommerce.payment.domain.entity.CreditHistory;
import co.ecommerce.payment.domain.entity.Payment;
import co.ecommerce.payment.domain.event.PaymentEvent;

import java.util.List;

public interface PaymentDomainService {

    PaymentEvent validateAndInitiatePayment(Payment payment,
                                            CreditEntry creditEntry,
                                            List<CreditHistory> creditHistories,
                                            List<String> failureMessages);

    PaymentEvent validateAndCancelPayment(Payment payment,
                                          CreditEntry creditEntry,
                                          List<CreditHistory> creditHistories,
                                          List<String> failureMessages);
}