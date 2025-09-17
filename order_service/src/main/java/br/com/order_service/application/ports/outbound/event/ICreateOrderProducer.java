package br.com.order_service.application.ports.outbound.event;

import br.com.order_service.domain.entity.Order;

public interface ICreateOrderProducer {

    void execute(Order order);
}
