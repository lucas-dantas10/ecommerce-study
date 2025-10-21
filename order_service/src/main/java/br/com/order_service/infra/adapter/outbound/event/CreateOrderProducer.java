package br.com.order_service.infra.adapter.outbound.event;

import br.com.order_service.application.ports.outbound.event.ICreateOrderProducer;
import br.com.order_service.infra.adapter.outbound.event.dto.order_created.OrderCreaterDto;
import br.com.order_service.infra.configuration.rabbitmq.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class CreateOrderProducer implements ICreateOrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public void execute(OrderCreaterDto order) {
        log.info("{} - order created - {}", LocalDateTime.now(), order);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_CREATED_EXCHANGE,
                RabbitMQConfig.ORDER_CREATED_ROUTING_KEY,
                order
        );
    }
}
