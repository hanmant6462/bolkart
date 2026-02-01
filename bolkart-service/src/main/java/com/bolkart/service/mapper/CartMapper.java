package com.bolkart.service.mapper;

import com.bolkart.common.dto.CartDto;
import com.bolkart.common.dto.CartItemDto;
import com.bolkart.data.entity.Cart;
import com.bolkart.data.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {
    @Mapping(source = "user.id", target = "userId")
    CartDto toDto(Cart cart);

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    CartItemDto toDto(CartItem cartItem);
}
