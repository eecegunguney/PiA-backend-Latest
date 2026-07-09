package com.pia.inventory.dto.request;

import com.pia.inventory.enums.CustomerType;
import com.pia.inventory.enums.Gender;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CustomerRequest(
        @NotBlank(message = "First name cannot be blank")
        @Size(min = 2, max = 100, message = "First name must be between 2 and 100 characters")
        String firstName,

        @NotBlank(message = "Last name cannot be blank")
        @Size(min = 2, max = 100, message = "Last name must be between 2 and 100 characters")
        String lastName,

        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Please provide a valid email address")
        String email,

        @NotBlank(message = "Phone number cannot be blank")
        @Pattern(regexp = "^[0-9]{10,11}$", message = "Phone number must be 10-11 digits")
        String phoneNumber,

        @NotNull(message = "Gender must be selected")
        Gender gender,

        @NotNull(message = "Birth date cannot be blank")
        @PastOrPresent(message = "Birth date cannot be in the future")
        LocalDate birthDate,

        @NotBlank(message = "City cannot be blank")
        @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
        String city,

        @NotBlank(message = "District cannot be blank")
        @Size(min = 2, max = 100, message = "District must be between 2 and 100 characters")
        String district,

        @NotNull(message = "Customer type must be selected")
        CustomerType customerType,

        @Size(max = 150, message = "Company name cannot exceed 150 characters")
        String companyName,

        @NotNull(message = "Active status must be specified")
        Boolean isActive
) {}
