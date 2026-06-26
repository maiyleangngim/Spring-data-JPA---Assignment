package org.example.ecommerce.features.order.dto;

import jakarta.validation.constraints.*;

import java.util.List;


public record CreateOrderRequest(
        @NotBlank(message = "Address is required")
        String address,
        @NotNull(message = "Discount is required")
        @Max(100)
        @Min(0)
        Float discount,
        @Size(max = 255)
        String remark,
        @NotEmpty(message = "Order line is required")
        List<OrderLineDto> orderLines
) {
}
