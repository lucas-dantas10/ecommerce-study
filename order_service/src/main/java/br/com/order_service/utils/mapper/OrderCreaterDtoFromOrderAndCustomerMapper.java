package br.com.order_service.utils.mapper;

import br.com.order_service.domain.entity.Customer;
import br.com.order_service.domain.entity.Order;
import br.com.order_service.infra.adapter.outbound.event.dto.order_created.CustomerDto;
import br.com.order_service.infra.adapter.outbound.event.dto.order_created.OrderCreaterDto;
import br.com.order_service.infra.adapter.outbound.event.dto.order_created.OrderItemCreaterDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderCreaterDtoFromOrderAndCustomerMapper {

    public OrderCreaterDto execute(Order order, Customer customer) {
        OrderCreaterDto orderCreaterDto = new OrderCreaterDto();
        CustomerDto customerDto = new CustomerDto(
                customer.getName(),
                customer.getEmail(),
                customer.getAddress());

        orderCreaterDto.setId(order.getId());

        List<OrderItemCreaterDto> items = order
            .items()
            .stream()
            .map(item -> {
                OrderItemCreaterDto orderItemCreaterDto = new OrderItemCreaterDto();
                orderItemCreaterDto.setId(item.getId());
                orderItemCreaterDto.setPrice(item.getPrice());
                orderItemCreaterDto.setProduct(item.getProduct());
                orderItemCreaterDto.setQuantity(item.getQuantity());

                return orderItemCreaterDto;
            })
            .toList();

        orderCreaterDto.setItems(items);
        orderCreaterDto.setCurrency(order.getCurrency());
        orderCreaterDto.setCustomer(customerDto);

        return orderCreaterDto;
    }
}
