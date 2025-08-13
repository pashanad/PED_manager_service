package ru.pavel.manager_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;
import ru.pavel.manager_service.entity.Product;
import ru.pavel.manager_service.model.response.CreateProductResponse;
import ru.pavel.manager_service.model.response.PageResponse;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    CreateProductResponse toCreateProductResponse(Product product);

    @Mapping(target = "page", expression = "java(page.getNumber() + 1)")
    PageResponse<Product> toPageResponse(Page<Product> page);
}
