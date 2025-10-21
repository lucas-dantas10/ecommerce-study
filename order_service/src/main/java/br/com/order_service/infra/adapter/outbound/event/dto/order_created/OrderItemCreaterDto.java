package br.com.order_service.infra.adapter.outbound.event.dto.order_created;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class OrderItemCreaterDto {

    @JsonProperty
    private Long id;

    @JsonProperty
    private String product;

    @JsonProperty
    private int quantity;

    @JsonProperty
    private double price;
}
