package org.example.ecommerce.features.order;

import org.example.ecommerce.features.order.dto.CreateOrderRequest;
import org.example.ecommerce.features.order.dto.OrderResponse;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface OrderService {
    OrderResponse createNew(CreateOrderRequest createOrderRequest);
    Page<OrderResponse> findAll(int pageNumber, int pageSize);

    OrderResponse findById(UUID id);

    void softDeleteById(UUID id);

    void deleteById(UUID id);

    void setPaymentStatus(UUID id);
}
