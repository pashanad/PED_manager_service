package ru.pavel.admin_service.service;

import ru.pavel.admin_service.entity.Product;
import ru.pavel.admin_service.model.request.CreateProductRequest;
import ru.pavel.admin_service.model.request.UpdateProductRequest;
import ru.pavel.admin_service.model.response.CreateProductResponse;
import ru.pavel.admin_service.model.response.PageResponse;

import java.util.UUID;

public interface ProductService {

    PageResponse<Product> getAllProducts(int page, int size);

    CreateProductResponse getProduct(UUID id);

    void createProduct(CreateProductRequest productReq);

    String updateProduct(UUID id, UpdateProductRequest request);

    String deleteProduct(UUID id);
}
