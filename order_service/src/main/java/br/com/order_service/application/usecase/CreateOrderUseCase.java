package br.com.order_service.application.usecase;

import br.com.order_service.infra.adapter.inbound.rest.dto.request.create.CreateOrderRequest;

public interface CreateOrderUseCase {

    void execute(CreateOrderRequest createOrderRequest);
}
