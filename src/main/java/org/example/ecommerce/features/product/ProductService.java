package org.example.ecommerce.features.product;

import org.example.ecommerce.features.product.dto.CreateProductRequest;
import org.example.ecommerce.features.product.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {

    Page<ProductResponse> findAll(int pageNumber, int pageSize);

    /**
     * Create a new product
     * @param createProductRequest
     * @return ProductResponse
     * @since 23-June-2026
     * @author leangngim
     */

    ProductResponse createNew(CreateProductRequest createProductRequest);

}
