package br.com.order_service.application.facade;

import br.com.order_service.application.ports.outbound.event.ICreateOrderProducer;
import br.com.order_service.application.usecase.CreateOrderUseCase;
import br.com.order_service.domain.entity.Order;
import br.com.order_service.infra.adapter.inbound.rest.dto.OrderRequestDto;
import br.com.order_service.utils.mapper.OrderCreaterDtoFromOrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateOrderFacade implements CreateOrderUseCase {

    private final ICreateOrderProducer createOrderProducer;
    private final OrderCreaterDtoFromOrderMapper orderCreaterDtoFromOrderMapper;

    public void execute(OrderRequestDto orderRequestDto) {
        Order order = new Order();
        order.addIem(orderRequestDto.productName(), orderRequestDto.quantity(), orderRequestDto.unitPrice());

        createOrderProducer.execute(
            orderCreaterDtoFromOrderMapper.execute(order)
        );
    }
}
