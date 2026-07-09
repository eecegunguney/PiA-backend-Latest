package com.pia.inventory.controller;

import com.pia.inventory.dto.request.ProductCatalogRequest;
import com.pia.inventory.dto.response.ProductCatalogResponse;
import com.pia.inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductCatalogResponse>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) com.pia.inventory.enums.ProductType productType) {
        return ResponseEntity.ok(productService.getAll(search, productType));
    }

    @GetMapping("/{productCode}")
    public ResponseEntity<ProductCatalogResponse> getByCode(@PathVariable String productCode) {
        return ResponseEntity.ok(productService.getByCode(productCode));
    }

    @PostMapping
    public ResponseEntity<ProductCatalogResponse> create(@Valid @RequestBody ProductCatalogRequest request) {
        return ResponseEntity.ok(productService.create(request));
    }

    @PutMapping("/{productCode}")
    public ResponseEntity<ProductCatalogResponse> update(@PathVariable String productCode, @Valid @RequestBody ProductCatalogRequest request) {
        return ResponseEntity.ok(productService.update(productCode, request));
    }

    @DeleteMapping("/{productCode}")
    public ResponseEntity<Void> delete(@PathVariable String productCode) {
        productService.delete(productCode);
        return ResponseEntity.noContent().build();
    }
}
