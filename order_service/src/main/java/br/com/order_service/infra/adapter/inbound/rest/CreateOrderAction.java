package br.com.order_service.infra.adapter.inbound.rest;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/order")
public class CreateOrderAction {

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public void execute() {

    }
}
