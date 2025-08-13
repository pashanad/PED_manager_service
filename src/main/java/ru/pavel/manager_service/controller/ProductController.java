package ru.pavel.admin_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.pavel.admin_service.entity.Product;
import ru.pavel.admin_service.model.request.CreateProductRequest;
import ru.pavel.admin_service.model.request.UpdateProductRequest;
import ru.pavel.admin_service.model.response.CreateProductResponse;
import ru.pavel.admin_service.model.response.PageResponse;
import ru.pavel.admin_service.service.ProductService;

import java.util.UUID;

import static ru.pavel.admin_service.constants.ApiConstants.PRODUCT_URL;

@RestController
@RequiredArgsConstructor
@RequestMapping(PRODUCT_URL)
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<PageResponse<Product>> getAllProducts(@RequestParam(defaultValue = "1") int page,
                                                                @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(productService.getAllProducts(page, size));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/create")
    public void createProduct(@Valid @RequestBody CreateProductRequest product) {
        productService.createProduct(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateProductResponse> getProduct(@PathVariable UUID id) {
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable UUID id, @RequestBody UpdateProductRequest request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable UUID id){
        return ResponseEntity.ok(productService.deleteProduct(id));
    }
}
