package org.example.ecommerce.features.order;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ecommerce.features.category.Category;
import org.example.ecommerce.features.file.dto.FileUploadResponse;
import org.example.ecommerce.features.order.dto.CreateOrderRequest;
import org.example.ecommerce.features.order.dto.OrderLineDto;
import org.example.ecommerce.features.order.dto.OrderResponse;
import org.example.ecommerce.features.product.Product;
import org.example.ecommerce.features.product.ProductRepository;
import org.example.ecommerce.security.SecurityUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService{
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponse createNew(CreateOrderRequest createOrderRequest) {
        List<OrderLine> orderLines = new ArrayList<>();
        final Order order = orderMapper.mapCreateOrderRequestToOrder(createOrderRequest);
        boolean isValidTrue = createOrderRequest.orderLines().stream()
                .allMatch(orderLineDto -> {
                    Optional<Product> optionalProduct = productRepository.findByCode(orderLineDto.code());
                    if(optionalProduct.isPresent()){
                        OrderLine orderLine = new OrderLine();
                        orderLine.setProduct(optionalProduct.get());
                        orderLine.setQty(optionalProduct.get().getQty());
                        orderLine.setOrder(order);
                        orderLine.setUnitPrice(optionalProduct.get().getUnitPrice());
                        orderLines.add(orderLine);
                        return true;
                    }
                    return false;
                });
        if(!isValidTrue){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid order line.");
        }


        order.setOrderLines(orderLines);

        order.setCustomerId(SecurityUtils.extractUserId());

        order.setIsDeleted(false);
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus(false);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.mapOrderToOrderResponse(savedOrder);
    }

    @Override
    public Page<OrderResponse> findAll(int pageNumber, int pageSize) {
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortById);
        Page<Order> orderResponse = orderRepository.findAll(pageable);
        return orderResponse.map(orderMapper::mapOrderToOrderResponse);
    }

    @Override
    public OrderResponse findById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "order code not found"
                ));
        return orderMapper.mapOrderToOrderResponse(order);
    }

    @Override
    public void softDeleteById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order code not found"
                ));
        order.setIsDeleted(true);
        orderRepository.save(order);
    }

    @Override
    public void deleteById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order code not found"
                ));
        orderRepository.delete(order);

    }

    @Override
    public void setPaymentStatus(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order code not found"
                ));
        order.setStatus(true);
        orderRepository.save(order);
    }
}
