package com.bolkart.service.impl;

import com.bolkart.common.dto.OrderDto;
import com.bolkart.common.enums.OrderStatus;
import com.bolkart.common.enums.PaymentStatus;
import com.bolkart.common.exception.ResourceNotFoundException;
import com.bolkart.data.entity.*;
import com.bolkart.data.repository.*;
import com.bolkart.service.CartService;
import com.bolkart.service.OrderService;
import com.bolkart.service.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;
    private final CartService cartService;

    @Override
    @Transactional
    public OrderDto placeOrder(String userEmail, Long addressId, String paymentMethod) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "user", userEmail));
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = Order.builder()
                .user(user)
                .orderDate(LocalDateTime.now())
                .status(OrderStatus.PENDING)
                .totalAmount(cart.getTotalPrice())
                .shippingAddress(address)
                .build();

        List<OrderItem> orderItems = cart.getItems().stream().map(cartItem -> {
            return OrderItem.builder()
                    .order(order)
                    .product(cartItem.getProduct())
                    .quantity(cartItem.getQuantity())
                    .price(cartItem.getProduct().getPrice())
                    .build();
        }).collect(Collectors.toList());

        order.setItems(orderItems);

        Payment payment = Payment.builder()
                .order(order)
                .paymentMethod(paymentMethod)
                .status(PaymentStatus.COMPLETED) // Simulating successful payment
                .amount(cart.getTotalPrice())
                .paymentDate(LocalDateTime.now())
                .build();
        
        order.setPayment(payment);

        Order savedOrder = orderRepository.save(order);

        // Clear cart
        cartService.clearCart(userEmail);

        return orderMapper.toDto(savedOrder);
    }

    @Override
    public OrderDto getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        return orderMapper.toDto(order);
    }

    @Override
    public List<OrderDto> getUserOrders(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
        return orderRepository.findByUserId(user.getId()).stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public OrderDto cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new RuntimeException("Cannot cancel delivered order");
        }

        order.setStatus(OrderStatus.CANCELLED);
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }
}
