package br.com.payment_service.infra.adapter.outbound.event.producer;

import br.com.payment_service.application.ports.outbound.event.producer.IPaymentApprovedEvent;
import br.com.payment_service.domain.entity.Payment;
import br.com.payment_service.infra.adapter.outbound.event.dto.producer.PaymentApprovedDto;
import br.com.payment_service.infra.configuration.rabbitmq.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentApprovedEvent implements IPaymentApprovedEvent {

    private final RabbitTemplate rabbitTemplate;

    public void execute(PaymentApprovedDto paymentApprovedDto) {
        log.info("{} - payment approved - {}", LocalDateTime.now(), paymentApprovedDto);

        rabbitTemplate.convertAndSend(RabbitMQConfig.PAYMENT_EXCHANGE,
                RabbitMQConfig.PAYMENT_APPROVED_ROUTING_KEY,
                paymentApprovedDto);
    }
}
