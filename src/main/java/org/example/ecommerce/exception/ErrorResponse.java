package org.example.ecommerce.exception;


import lombok.Builder;

@Builder
public record ErrorResponse<T>(
        Boolean status,
        String code,
        String message,
        T errors

) {

}
