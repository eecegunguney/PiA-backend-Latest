package com.pia.inventory.service;

import com.pia.inventory.dto.request.CustomerInventoryRequest;
import com.pia.inventory.dto.response.CustomerInventoryResponse;
import com.pia.inventory.entity.Customer;
import com.pia.inventory.entity.CustomerInventory;
import com.pia.inventory.entity.ProductCatalog;
import com.pia.inventory.entity.SalesChannel;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.CustomerInventoryRepository;
import com.pia.inventory.repository.CustomerRepository;
import com.pia.inventory.repository.ProductRepository;
import com.pia.inventory.repository.SalesChannelRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CustomerInventoryService {

    private final CustomerInventoryRepository customerInventoryRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final SalesChannelRepository salesChannelRepository;

    public CustomerInventoryService(CustomerInventoryRepository customerInventoryRepository,
                                     CustomerRepository customerRepository,
                                     ProductRepository productRepository,
                                     SalesChannelRepository salesChannelRepository) {
        this.customerInventoryRepository = customerInventoryRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.salesChannelRepository = salesChannelRepository;
    }

    public Page<CustomerInventoryResponse> getAll(Pageable pageable) {
        return customerInventoryRepository.findAll(pageable).map(this::toResponse);
    }

    public Page<CustomerInventoryResponse> getByCustomerId(Long customerId, Pageable pageable) {
        return customerInventoryRepository.findByCustomerCustomerId(customerId, pageable).map(this::toResponse);
    }

    public CustomerInventoryResponse getById(Long customerInventoryId) {
        return toResponse(findEntity(customerInventoryId));
    }

    @Transactional
    public CustomerInventoryResponse create(CustomerInventoryRequest request) {
        CustomerInventory customerInventory = new CustomerInventory();
        applyRequest(customerInventory, request);
        return toResponse(customerInventoryRepository.save(customerInventory));
    }

    @Transactional
    public CustomerInventoryResponse update(Long customerInventoryId, CustomerInventoryRequest request) {
        CustomerInventory customerInventory = findEntity(customerInventoryId);
        applyRequest(customerInventory, request);
        return toResponse(customerInventoryRepository.save(customerInventory));
    }

    @Transactional
    public void delete(Long customerInventoryId) {
        customerInventoryRepository.delete(findEntity(customerInventoryId));
    }

    private CustomerInventory findEntity(Long customerInventoryId) {
        return customerInventoryRepository.findById(customerInventoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Envanter kaydı bulunamadı: " + customerInventoryId));
    }

    private void applyRequest(CustomerInventory customerInventory, CustomerInventoryRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + request.customerId()));
        ProductCatalog product = productRepository.findById(request.productCode())
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + request.productCode()));
        SalesChannel salesChannel = salesChannelRepository.findById(request.salesChannelId())
                .orElseThrow(() -> new ResourceNotFoundException("Satış kanalı bulunamadı: " + request.salesChannelId()));

        customerInventory.setCustomer(customer);
        customerInventory.setProduct(product);
        customerInventory.setSalesChannel(salesChannel);
        customerInventory.setOrderDate(request.orderDate());
        customerInventory.setStatus(request.status());
    }

    private CustomerInventoryResponse toResponse(CustomerInventory entity) {
        return new CustomerInventoryResponse(
                entity.getCustomerInventoryId(),
                entity.getCustomer().getCustomerId(),
                entity.getCustomer().getFirstName() + " " + entity.getCustomer().getLastName(),
                entity.getProduct().getProductCode(),
                entity.getProduct().getProductName(),
                entity.getSalesChannel().getSalesChannelId(),
                entity.getSalesChannel().getChannelName(),
                entity.getOrderDate(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
