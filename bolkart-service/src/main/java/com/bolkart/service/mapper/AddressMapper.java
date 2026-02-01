package com.bolkart.service.mapper;

import com.bolkart.common.dto.AddressDto;
import com.bolkart.data.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressDto toDto(Address address);
    
    @Mapping(target = "user", ignore = true)
    Address toEntity(AddressDto dto);
}
