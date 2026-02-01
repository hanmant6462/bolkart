package com.bolkart.service;

import com.bolkart.common.dto.OrderDto;
import java.util.List;

public interface OrderService {
    OrderDto placeOrder(String userEmail, Long addressId, String paymentMethod);
    OrderDto getOrderById(Long orderId);
    List<OrderDto> getUserOrders(String userEmail);
    OrderDto cancelOrder(Long orderId);
}
