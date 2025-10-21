package br.com.order_service.infra.adapter.inbound.rest.dto.request.create;

import java.util.List;

public record CreateOrderRequest(
        CustomerRequest customer,
        String currency,
        List<ItemRequest> items
) {
}
