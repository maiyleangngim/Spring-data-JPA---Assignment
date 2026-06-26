package org.example.ecommerce.features.order;

import org.example.ecommerce.features.order.dto.CreateOrderRequest;
import org.example.ecommerce.features.order.dto.OrderResponse;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order mapCreateOrderRequestToOrder(CreateOrderRequest createOrderRequest);

    OrderResponse mapOrderToOrderResponse(Order order);

}
