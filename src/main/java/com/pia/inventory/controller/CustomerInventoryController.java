package com.pia.inventory.controller;

import com.pia.inventory.dto.request.CustomerInventoryRequest;
import com.pia.inventory.dto.response.CustomerInventoryResponse;
import com.pia.inventory.service.CustomerInventoryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer-inventories")
public class CustomerInventoryController {

    private final CustomerInventoryService customerInventoryService;

    public CustomerInventoryController(CustomerInventoryService customerInventoryService) {
        this.customerInventoryService = customerInventoryService;
    }

    @GetMapping
    public ResponseEntity<Page<CustomerInventoryResponse>> getAll(
            @RequestParam(required = false) Long customerId,
            @PageableDefault(size = 20) Pageable pageable) {
        if (customerId != null) {
            return ResponseEntity.ok(customerInventoryService.getByCustomerId(customerId, pageable));
        }
        return ResponseEntity.ok(customerInventoryService.getAll(pageable));
    }

    @GetMapping("/{customerInventoryId}")
    public ResponseEntity<CustomerInventoryResponse> getById(@PathVariable Long customerInventoryId) {
        return ResponseEntity.ok(customerInventoryService.getById(customerInventoryId));
    }

    @PostMapping
    public ResponseEntity<CustomerInventoryResponse> create(@Valid @RequestBody CustomerInventoryRequest request) {
        return ResponseEntity.ok(customerInventoryService.create(request));
    }

    @PutMapping("/{customerInventoryId}")
    public ResponseEntity<CustomerInventoryResponse> update(@PathVariable Long customerInventoryId, @Valid @RequestBody CustomerInventoryRequest request) {
        return ResponseEntity.ok(customerInventoryService.update(customerInventoryId, request));
    }

    @DeleteMapping("/{customerInventoryId}")
    public ResponseEntity<Void> delete(@PathVariable Long customerInventoryId) {
        customerInventoryService.delete(customerInventoryId);
        return ResponseEntity.noContent().build();
    }
}
