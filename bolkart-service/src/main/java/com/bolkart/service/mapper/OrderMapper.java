package com.bolkart.service.mapper;

import com.bolkart.common.dto.OrderDto;
import com.bolkart.common.dto.OrderItemDto;
import com.bolkart.data.entity.Order;
import com.bolkart.data.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {AddressMapper.class})
public interface OrderMapper {
    @Mapping(source = "user.id", target = "userId")
    OrderDto toDto(Order order);

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    OrderItemDto toDto(OrderItem orderItem);
}
