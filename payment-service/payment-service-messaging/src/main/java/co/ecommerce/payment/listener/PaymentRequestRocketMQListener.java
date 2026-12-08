package co.ecommerce.payment.listener;

import co.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import co.ecommerce.payment.mapper.PaymentMessagingMapper;
import co.ecommerce.rocketmq.consumer.RocketMQConsumer;
import co.ecommerce.rocketmq.model.PaymentOrderStatus;
import co.ecommerce.rocketmq.model.PaymentRequestModel;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@RocketMQMessageListener(
        topic = "ecommerce_order",
        consumerGroup = "${spring.application.name}-group"
)
@Slf4j
@Component
public class PaymentRequestRocketMQListener extends RocketMQConsumer<PaymentRequestModel> {

    private final PaymentRequestMessageListener paymentRequestMessageListener;
    private final PaymentMessagingMapper paymentMessagingMapper;

    protected PaymentRequestRocketMQListener(JsonMapper jsonMapper,
                                             PaymentRequestMessageListener paymentRequestMessageListener,
                                             PaymentMessagingMapper paymentMessagingMapper) {
        super(jsonMapper);
        this.paymentRequestMessageListener = paymentRequestMessageListener;
        this.paymentMessagingMapper = paymentMessagingMapper;
    }

    @Override
    protected void handle(Message<PaymentRequestModel> message) {
        PaymentRequestModel paymentRequestModel = message.getPayload();
        log.info("Received payment request: {}", paymentRequestModel);

        if (paymentRequestModel.paymentOrderStatus() == PaymentOrderStatus.PENDING) {
            log.info("Start completePayment with orderId: {}", paymentRequestModel.orderId());
            // TODO: start completePayment
            paymentRequestMessageListener.completePayment(
                    paymentMessagingMapper.toCreatePaymentCommand(paymentRequestModel)
            );
        } else if (paymentRequestModel.paymentOrderStatus() == PaymentOrderStatus.CANCELLED) {
            log.info("Start cancelPayment with orderId: {}", paymentRequestModel.orderId());
            // TODO: start cancelPayment
            paymentRequestMessageListener.cancelPayment(
                    paymentMessagingMapper.toCreatePaymentCommand(paymentRequestModel)
            );
        }
    }
}
