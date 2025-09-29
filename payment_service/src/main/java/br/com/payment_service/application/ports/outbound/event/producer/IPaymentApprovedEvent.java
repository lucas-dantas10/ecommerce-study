package br.com.payment_service.application.ports.outbound.event.producer;

import br.com.payment_service.infra.adapter.outbound.event.dto.producer.PaymentApprovedDto;

public interface IPaymentApprovedEvent {

    void execute(PaymentApprovedDto paymentApprovedDto);
}
