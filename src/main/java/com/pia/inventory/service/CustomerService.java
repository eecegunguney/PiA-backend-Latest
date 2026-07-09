package com.pia.inventory.service;

import com.pia.inventory.dto.request.CustomerRequest;
import com.pia.inventory.dto.response.CustomerResponse;
import com.pia.inventory.entity.Customer;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Page<CustomerResponse> getAll(Pageable pageable) {
        return getAll(null, null, null, pageable);
    }

    public Page<CustomerResponse> getAll(String search, String city, com.pia.inventory.enums.CustomerType customerType, Pageable pageable) {
        String searchParam = (search == null || search.trim().isEmpty()) ? null : search.trim();
        String cityParam = (city == null || city.trim().isEmpty() || city.equalsIgnoreCase("All")) ? null : city.trim();
        return customerRepository.searchAndFilter(searchParam, cityParam, customerType, pageable).map(this::toResponse);
    }

    public CustomerResponse getById(Long customerId) {
        return toResponse(findEntity(customerId));
    }

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer();
        applyRequest(customer, request);
        customer.setRegistrationDate(LocalDate.now());
        return toResponse(customerRepository.save(customer));
    }

    public CustomerResponse update(Long customerId, CustomerRequest request) {
        Customer customer = findEntity(customerId);
        applyRequest(customer, request);
        return toResponse(customerRepository.save(customer));
    }

    public void delete(Long customerId) {
        Customer customer = findEntity(customerId);
        customerRepository.delete(customer);
    }

    private Customer findEntity(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + customerId));
    }

    private void applyRequest(Customer customer, CustomerRequest request) {
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setPhoneNumber(request.phoneNumber());
        customer.setGender(request.gender());
        customer.setBirthDate(request.birthDate());
        customer.setCity(request.city());
        customer.setDistrict(request.district());
        customer.setCustomerType(request.customerType());
        customer.setCompanyName(request.companyName());
        customer.setIsActive(request.isActive());
    }

    private CustomerResponse toResponse(Customer entity) {
        return new CustomerResponse(
                entity.getCustomerId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPhoneNumber(),
                entity.getGender(),
                entity.getBirthDate(),
                entity.getCity(),
                entity.getDistrict(),
                entity.getCustomerType(),
                entity.getCompanyName(),
                entity.getRegistrationDate(),
                entity.getIsActive()
        );
    }
}
