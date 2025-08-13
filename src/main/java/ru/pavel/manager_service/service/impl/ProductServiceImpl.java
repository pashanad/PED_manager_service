package ru.pavel.admin_service.service.impl;


import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.pavel.admin_service.entity.Product;
import ru.pavel.admin_service.mapper.ProductMapper;
import ru.pavel.admin_service.model.request.CreateProductRequest;
import ru.pavel.admin_service.model.request.UpdateProductRequest;
import ru.pavel.admin_service.model.response.CreateProductResponse;
import ru.pavel.admin_service.model.response.PageResponse;
import ru.pavel.admin_service.repository.ProductRepository;
import ru.pavel.admin_service.service.ProductService;

import java.util.HashMap;
import java.util.UUID;

import static ru.pavel.admin_service.error_message.ErrorMessages.PRODUCT_NOT_FOUND;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    @Override
    @Transactional
    public void createProduct(CreateProductRequest productReq) {
        Product product = Product.builder()
                .name(productReq.name())
                .description(productReq.description())
                .feature(productReq.feature() != null ? productReq.feature() : new HashMap<>())
                .build();



        productRepository.save(product);
    }

    @Override
    @Transactional
    public String deleteProduct(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(PRODUCT_NOT_FOUND));
        String name = product.getName();
        productRepository.delete(product);
        return "Товар: " + name + ", Успешно удален";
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
    public String updateProduct(UUID id, UpdateProductRequest request) {
        Product oldProduct = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(PRODUCT_NOT_FOUND));
        String oldName = oldProduct.getName();

        oldProduct.setName(request.name());
        if (request.description() != null){
            oldProduct.setDescription(request.description());
        }
        if (request.feature() != null) {
            oldProduct.getFeature().putAll(request.feature());
        }
        productRepository.save(oldProduct);

        return "Товар: " + oldName + ", Успешно обновлен";
    }
}
