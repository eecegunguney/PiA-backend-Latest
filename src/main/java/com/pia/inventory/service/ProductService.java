package com.pia.inventory.service;

import com.pia.inventory.dto.request.ProductCatalogRequest;
import com.pia.inventory.dto.response.ProductCatalogResponse;
import com.pia.inventory.entity.ProductCatalog;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductCatalogResponse> getAll() {
        return getAll(null, null);
    }

    public List<ProductCatalogResponse> getAll(String search, com.pia.inventory.enums.ProductType productType) {
        String searchParam = (search == null || search.trim().isEmpty()) ? null : search.trim();
        return productRepository.searchAndFilter(searchParam, productType)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductCatalogResponse getByCode(String productCode) {
        ProductCatalog product = productRepository.findById(productCode)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productCode));
        return toResponse(product);
    }

    public ProductCatalogResponse create(ProductCatalogRequest request) {
        ProductCatalog product = toEntity(request);
        ProductCatalog saved = productRepository.save(product);
        return toResponse(saved);
    }

    private ProductCatalogResponse toResponse(ProductCatalog entity) {
        return new ProductCatalogResponse(
                entity.getProductCode(),
                entity.getProductName(),
                entity.getProductType(),
                entity.getInventoryCategory(),
                entity.getBasePrice()
        );
    }

    private ProductCatalog toEntity(ProductCatalogRequest request) {
        ProductCatalog product = new ProductCatalog();
        product.setProductCode(request.productCode());
        product.setProductName(request.productName());
        product.setProductType(request.productType());
        product.setInventoryCategory(request.inventoryCategory());
        product.setBasePrice(request.basePrice());
        return product;
    }

    @Transactional
    public ProductCatalogResponse update(String productCode, ProductCatalogRequest request) {
        ProductCatalog product = productRepository.findById(productCode)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productCode));
        product.setProductName(request.productName());
        product.setProductType(request.productType());
        product.setInventoryCategory(request.inventoryCategory());
        product.setBasePrice(request.basePrice());
        ProductCatalog saved = productRepository.save(product);
        return toResponse(saved);
    }

    @Transactional
    public void delete(String productCode) {
        ProductCatalog product = productRepository.findById(productCode)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productCode));
        productRepository.delete(product);
    }
}
