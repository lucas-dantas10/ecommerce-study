package br.com.payment_service.utils.mapper;

import br.com.payment_service.domain.entity.Payment;
import br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created.OrderItemDto;
import br.com.payment_service.infra.adapter.outbound.event.dto.producer.ItemDto;
import br.com.payment_service.infra.adapter.outbound.event.dto.producer.PaymentApprovedDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PaymentApprovedDtoFromPaymentMapper {

    public PaymentApprovedDto execute(Payment payment, List<OrderItemDto> items) {
        List<ItemDto> itemDtos = items.stream().map(item -> new ItemDto(item.id(), item.quantity())).toList();

        return new PaymentApprovedDto(payment.getId(), payment.getOrderId(), itemDtos);
    }
}
