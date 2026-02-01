package com.bolkart.service.mapper;

import com.bolkart.common.dto.CategoryDto;
import com.bolkart.data.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toDto(Category category);
    
    @Mapping(target = "products", ignore = true)
    Category toEntity(CategoryDto dto);
}
