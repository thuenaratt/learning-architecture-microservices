package co.ecommerce.payment.domain.port.input.message;

import co.ecommerce.payment.domain.dto.CreatePaymentCommand;

public interface PaymentRequestMessageListener {
    void completePayment(CreatePaymentCommand createPaymentCommand);
    void cancelPayment(CreatePaymentCommand cancelPaymentCommand);
}
