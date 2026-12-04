package co.ecommerce.order.messaging;

import co.ecommerce.order.domain.event.OrderCreatedEvent;
import co.ecommerce.order.domain.port.output.Publisher.OrderCreatedMessagePublisher;
import co.ecommerce.rocketmq.model.PaymentRequestModel;
import co.ecommerce.rocketmq.producer.RocketMQProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.messaging.Message;
import org.springframework.messaging.core.MessageSendingOperations;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;



@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreatedMessagePublisher {
    private final RocketMQProducer rocketMQProducer;
//    private final MessageSendingOperations messageSendingOperations;

    @Override
    public void publish(OrderCreatedEvent domainEvent) {
        String orderId = domainEvent.getOrder().getId().value().toString();
        log.info("Order created event published: {}", orderId);

//        Map DomainEvent to contract model
        PaymentRequestModel paymentRequestModel = PaymentRequestModel.builder()
                .orderId(orderId)
                .customerId(domainEvent.getOrder().getCustomerId().value().toString())
                .build();

        Message<PaymentRequestModel> message = MessageBuilder.withPayload(paymentRequestModel)
                .setHeader(MessageConst.PROPERTY_TAGS,"created")
                .setHeader(MessageConst.PROPERTY_KEYS,orderId)
                .build();

        rocketMQProducer.send("ecommerce_order", "created", message);
    }
}
