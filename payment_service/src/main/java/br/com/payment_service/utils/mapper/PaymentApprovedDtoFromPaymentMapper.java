package br.com.payment_service.utils.mapper;

import br.com.payment_service.domain.entity.Payment;
import br.com.payment_service.infra.adapter.outbound.event.dto.producer.PaymentApprovedDto;
import org.springframework.stereotype.Component;

@Component
public class PaymentApprovedDtoFromPaymentMapper {

    public PaymentApprovedDto execute(Payment payment) {
        return new PaymentApprovedDto(payment.getId(), payment.getOrderId(), payment.getAmount());
    }
}
