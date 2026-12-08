package co.ecommerce.order.messaging.mapper;

import co.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import co.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import co.ecommerce.rocketmq.model.PaymentResponseModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMessagingMapper {

    CompleteOrderPaymentCommand paymentResponseModelToCompleteOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );

    CancelOrderPaymentCommand paymentResponseModelToCancelOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );
}
