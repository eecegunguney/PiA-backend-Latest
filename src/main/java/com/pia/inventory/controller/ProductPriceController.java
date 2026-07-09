package com.pia.inventory.controller;

import com.pia.inventory.dto.request.ProductPriceRequest;
import com.pia.inventory.dto.response.ProductPriceResponse;
import com.pia.inventory.service.ProductPriceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-prices")
public class ProductPriceController {

    private final ProductPriceService productPriceService;

    public ProductPriceController(ProductPriceService productPriceService) {
        this.productPriceService = productPriceService;
    }

    @GetMapping
    public ResponseEntity<List<ProductPriceResponse>> getAll() {
        return ResponseEntity.ok(productPriceService.getAll());
    }

    @GetMapping("/{productPriceId}")
    public ResponseEntity<ProductPriceResponse> getById(@PathVariable Long productPriceId) {
        return ResponseEntity.ok(productPriceService.getById(productPriceId));
    }

    @PostMapping
    public ResponseEntity<ProductPriceResponse> create(@Valid @RequestBody ProductPriceRequest request) {
        return ResponseEntity.ok(productPriceService.create(request));
    }

    @PutMapping("/{productPriceId}")
    public ResponseEntity<ProductPriceResponse> update(@PathVariable Long productPriceId, @Valid @RequestBody ProductPriceRequest request) {
        return ResponseEntity.ok(productPriceService.update(productPriceId, request));
    }

    @DeleteMapping("/{productPriceId}")
    public ResponseEntity<Void> delete(@PathVariable Long productPriceId) {
        productPriceService.delete(productPriceId);
        return ResponseEntity.noContent().build();
    }
}
