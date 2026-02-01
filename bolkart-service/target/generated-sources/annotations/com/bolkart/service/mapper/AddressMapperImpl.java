package com.bolkart.service.mapper;

import com.bolkart.common.dto.AddressDto;
import com.bolkart.data.entity.Address;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-01T14:55:21+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.45.0.v20260128-0750, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class AddressMapperImpl implements AddressMapper {

    @Override
    public AddressDto toDto(Address address) {
        if ( address == null ) {
            return null;
        }

        AddressDto addressDto = new AddressDto();

        addressDto.setId( address.getId() );
        addressDto.setStreet( address.getStreet() );
        addressDto.setCity( address.getCity() );
        addressDto.setState( address.getState() );
        addressDto.setZipCode( address.getZipCode() );
        addressDto.setCountry( address.getCountry() );

        return addressDto;
    }

    @Override
    public Address toEntity(AddressDto dto) {
        if ( dto == null ) {
            return null;
        }

        Address.AddressBuilder address = Address.builder();

        address.id( dto.getId() );
        address.street( dto.getStreet() );
        address.city( dto.getCity() );
        address.state( dto.getState() );
        address.zipCode( dto.getZipCode() );
        address.country( dto.getCountry() );

        return address.build();
    }
}
