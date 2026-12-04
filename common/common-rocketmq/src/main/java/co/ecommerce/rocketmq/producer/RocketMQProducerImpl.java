package co.ecommerce.rocketmq.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.autoconfigure.RocketMQAutoConfiguration;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.messaging.Message;

@AutoConfiguration(after = RocketMQAutoConfiguration.class)
@ConditionalOnBean(RocketMQTemplate.class)
@ConditionalOnMissingBean(RocketMQProducer.class)
@RequiredArgsConstructor
@Slf4j
public class RocketMQProducerImpl implements RocketMQProducer {
    private final RocketMQTemplate rocketMQTemplate;

    @Override
    public void send(String topic, String tag, Message<?> message) {
        rocketMQTemplate.send(
                String.format("%s:%s", topic, tag),
                message
        );
    }
}
