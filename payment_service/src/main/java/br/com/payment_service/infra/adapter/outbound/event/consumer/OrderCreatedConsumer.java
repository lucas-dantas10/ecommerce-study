package br.com.payment_service.infra.adapter.outbound.event.consumer;

import br.com.payment_service.application.ports.outbound.event.consumer.IOrderCreatedConsumer;
import br.com.payment_service.application.ports.outbound.event.producer.IPaymentApprovedEvent;
import br.com.payment_service.domain.entity.Payment;
import br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created.OrderCreatedDto;
import br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created.OrderItemDto;
import br.com.payment_service.infra.configuration.rabbitmq.RabbitMQConfig;
import br.com.payment_service.utils.mapper.PaymentApprovedDtoFromPaymentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderCreatedConsumer implements IOrderCreatedConsumer {

    private final IPaymentApprovedEvent paymentApprovedEvent;
    private final PaymentApprovedDtoFromPaymentMapper paymentApprovedDtoFromPaymentMapper;

    @RabbitListener(queues = RabbitMQConfig.ORDER_CREATED_QUEUE)
    public void execute(OrderCreatedDto order) {
        log.info("{} - consumes order created - message {}", LocalDateTime.now(), order);

        double totalAmount = 0;

        for (OrderItemDto item : order.items()) {
            totalAmount += item.getTotal();
        }

        Payment payment = new Payment(1L, order.id(), totalAmount);

        paymentApprovedEvent.execute(paymentApprovedDtoFromPaymentMapper.execute(payment));
    }
}
