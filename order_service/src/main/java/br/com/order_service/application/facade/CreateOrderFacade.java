package br.com.order_service.application.facade;

import br.com.order_service.application.ports.outbound.event.ICreateOrderProducer;
import br.com.order_service.application.usecase.CreateOrderUseCase;
import br.com.order_service.domain.entity.Customer;
import br.com.order_service.domain.entity.Order;
import br.com.order_service.infra.adapter.inbound.rest.dto.request.create.CreateOrderRequest;
import br.com.order_service.infra.adapter.inbound.rest.dto.request.create.CustomerRequest;
import br.com.order_service.utils.mapper.OrderCreaterDtoFromOrderAndCustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateOrderFacade implements CreateOrderUseCase {

    private final ICreateOrderProducer createOrderProducer;
    private final OrderCreaterDtoFromOrderAndCustomerMapper orderCreaterDtoFromOrderAndCustomerMapper;

    public void execute(CreateOrderRequest createOrderRequest) {
        CustomerRequest customerRequest = createOrderRequest.customer();
        Customer customer = new Customer(1L,
                customerRequest.name(),
                customerRequest.email(),
                customerRequest.address());

        Order order = new Order(1L, customer.getId(), createOrderRequest.currency());

        createOrderRequest.items().forEach(item -> {
            order.addIem(item.productName(),
                    item.quantity(),
                    item.unitPrice());
        });

        createOrderProducer.execute(
                orderCreaterDtoFromOrderAndCustomerMapper.execute(order, customer)
        );
    }
}
