package ru.pavel.manager_service.service;

import ru.pavel.manager_service.entity.Product;
import ru.pavel.manager_service.model.request.CreateProductRequest;
import ru.pavel.manager_service.model.request.UpdateProductRequest;
import ru.pavel.manager_service.model.response.CreateProductResponse;
import ru.pavel.manager_service.model.response.PageResponse;

import java.util.UUID;

public interface ProductService {

    PageResponse<Product> getAllProducts(int page, int size);

    CreateProductResponse getProduct(UUID id);

    void createProduct(CreateProductRequest productReq, UUID userId);

    String updateProduct(UUID ProductId, UpdateProductRequest request, UUID userId);

    String deleteProduct(UUID id, UUID userId);
}
