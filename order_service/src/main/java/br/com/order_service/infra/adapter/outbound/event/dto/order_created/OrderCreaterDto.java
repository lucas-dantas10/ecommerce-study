package br.com.order_service.infra.adapter.outbound.event.dto.order_created;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class OrderCreaterDto {

    @JsonProperty
    private Long id;

    @JsonProperty
    private String currency;

    @JsonProperty
    private CustomerDto customer;

    @JsonProperty
    private List<OrderItemCreaterDto> items;
}
