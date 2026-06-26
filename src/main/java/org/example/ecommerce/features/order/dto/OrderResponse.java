package org.example.ecommerce.features.order.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;


@Builder
public record OrderResponse(
        UUID id,
        String customer,
        String address,
        String remark,
        Float discount,
        Boolean status,
        LocalDateTime orderedAt,
        Boolean isDeleted

) {
}
