package org.example.ecommerce.features.product;

import org.example.ecommerce.features.product.dto.CreateProductRequest;
import org.example.ecommerce.features.product.dto.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product mapCreateProductRequestToProduct(CreateProductRequest createProductRequest);

    ProductResponse mapProductToProductResponse(Product product);
}
