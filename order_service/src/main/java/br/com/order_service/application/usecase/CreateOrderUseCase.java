package br.com.order_service.application.usecase;

import br.com.order_service.infra.adapter.inbound.rest.dto.OrderRequestDto;

public interface CreateOrderUseCase {

    void execute(OrderRequestDto orderRequestDto);
}
