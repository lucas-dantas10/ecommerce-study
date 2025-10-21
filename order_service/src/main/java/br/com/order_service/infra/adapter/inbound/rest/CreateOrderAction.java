package br.com.order_service.infra.adapter.inbound.rest;

import br.com.order_service.application.usecase.CreateOrderUseCase;
import br.com.order_service.infra.adapter.inbound.rest.dto.request.create.CreateOrderRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/order")
@RequiredArgsConstructor
public class CreateOrderAction {

    private final CreateOrderUseCase createOrderUseCase;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> execute(@RequestBody CreateOrderRequest createOrderRequest) {
        createOrderUseCase.execute(createOrderRequest);

        return ResponseEntity.ok().build();
    }
}
