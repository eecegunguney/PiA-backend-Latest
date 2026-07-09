package com.pia.inventory.service;

import com.pia.inventory.dto.request.ProductPriceRequest;
import com.pia.inventory.dto.response.ProductPriceResponse;
import com.pia.inventory.entity.ProductCatalog;
import com.pia.inventory.entity.ProductPrice;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.ProductPriceRepository;
import com.pia.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductPriceService {

    private final ProductPriceRepository productPriceRepository;
    private final ProductRepository productRepository;

    public ProductPriceService(ProductPriceRepository productPriceRepository, ProductRepository productRepository) {
        this.productPriceRepository = productPriceRepository;
        this.productRepository = productRepository;
    }

    public List<ProductPriceResponse> getAll() {
        return productPriceRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductPriceResponse getById(Long productPriceId) {
        return toResponse(findEntity(productPriceId));
    }

    @Transactional
    public ProductPriceResponse create(ProductPriceRequest request) {
        ProductPrice productPrice = new ProductPrice();
        applyRequest(productPrice, request);
        return toResponse(productPriceRepository.save(productPrice));
    }

    @Transactional
    public ProductPriceResponse update(Long productPriceId, ProductPriceRequest request) {
        ProductPrice productPrice = findEntity(productPriceId);
        applyRequest(productPrice, request);
        return toResponse(productPriceRepository.save(productPrice));
    }

    @Transactional
    public void delete(Long productPriceId) {
        productPriceRepository.delete(findEntity(productPriceId));
    }

    private ProductPrice findEntity(Long productPriceId) {
        return productPriceRepository.findById(productPriceId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün fiyatı bulunamadı: " + productPriceId));
    }

    private void applyRequest(ProductPrice productPrice, ProductPriceRequest request) {
        ProductCatalog product = productRepository.findById(request.productCode())
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + request.productCode()));

        productPrice.setProduct(product);
        productPrice.setYear(request.year());
        productPrice.setPrice(request.price());
    }

    private ProductPriceResponse toResponse(ProductPrice entity) {
        return new ProductPriceResponse(
                entity.getProductPriceId(),
                entity.getProduct().getProductCode(),
                entity.getProduct().getProductName(),
                entity.getYear(),
                entity.getPrice()
        );
    }
}
