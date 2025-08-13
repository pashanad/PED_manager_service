package ru.pavel.manager_service.service.impl;


import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.pavel.manager_service.entity.Product;
import ru.pavel.manager_service.exception.customException.CustomForbiddenException;
import ru.pavel.manager_service.mapper.ProductMapper;
import ru.pavel.manager_service.model.request.CreateProductRequest;
import ru.pavel.manager_service.model.request.UpdateProductRequest;
import ru.pavel.manager_service.model.response.CreateProductResponse;
import ru.pavel.manager_service.model.response.PageResponse;
import ru.pavel.manager_service.repository.ProductRepository;
import ru.pavel.manager_service.service.ProductService;

import java.nio.file.AccessDeniedException;
import java.util.HashMap;
import java.util.UUID;

import static ru.pavel.manager_service.error_message.ErrorMessages.FORBIDDEN_MESSAGE;
import static ru.pavel.manager_service.error_message.ErrorMessages.PRODUCT_EXISTS;
import static ru.pavel.manager_service.error_message.ErrorMessages.PRODUCT_NOT_FOUND;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    @Override
    @Transactional
    public void createProduct(CreateProductRequest productReq, UUID userId) {
        Product product = Product.builder()
                .name(productReq.name())
                .userId(userId)
                .description(productReq.description())
                .feature(productReq.feature() != null ? productReq.feature() : new HashMap<>())
                .build();

        if (productRepository.existsByName(product.getName())){
            throw new EntityExistsException(PRODUCT_EXISTS);
        }

        productRepository.save(product);
    }

    @Override
    @Transactional
    public String deleteProduct(UUID id, UUID userId) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(PRODUCT_NOT_FOUND));

        if (product.getUserId().equals(userId)) {
            String name = product.getName();
            productRepository.delete(product);
            return "Товар: " + name + ", Успешно удален";
        }else {
            throw new CustomForbiddenException(FORBIDDEN_MESSAGE);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<Product> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<Product> productPage = productRepository.findAll(pageable);
        return productMapper.toPageResponse(productPage);
    }

    @Override
    @Transactional(readOnly = true)
    public CreateProductResponse getProduct(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(PRODUCT_NOT_FOUND));
        return productMapper.toCreateProductResponse(product);
    }

    @Override
    @Transactional
    public String updateProduct(UUID id, UpdateProductRequest request, UUID userId) {
        Product oldProduct = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(PRODUCT_NOT_FOUND));
        if (oldProduct.getUserId().equals(userId)) {
            String oldName = oldProduct.getName();

            oldProduct.setName(request.name());
            if (request.description() != null) {
                oldProduct.setDescription(request.description());
            }
            if (request.feature() != null) {
                oldProduct.getFeature().putAll(request.feature());
            }
            productRepository.save(oldProduct);

            return "Товар: " + oldName + ", Успешно обновлен";
        }
        return FORBIDDEN_MESSAGE;
    }
}
