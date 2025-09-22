package br.com.order_service.utils.mapper;

import br.com.order_service.domain.entity.Order;
import br.com.order_service.infra.adapter.outbound.event.dto.OrderCreaterDto;
import br.com.order_service.infra.adapter.outbound.event.dto.OrderItemCreaterDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderCreaterDtoFromOrderMapper {

    public OrderCreaterDto execute(Order order) {
        OrderCreaterDto orderCreaterDto = new OrderCreaterDto();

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

        return orderCreaterDto;
    }
}
