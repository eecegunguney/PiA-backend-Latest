package com.pia.inventory.dto.response;

import com.pia.inventory.enums.CustomerType;
import com.pia.inventory.enums.Gender;

import java.time.LocalDate;

public record CustomerResponse(
        Long customerId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Gender gender,
        LocalDate birthDate,
        String city,
        String district,
        CustomerType customerType,
        String companyName,
        LocalDate registrationDate,
        Boolean isActive
) {}
