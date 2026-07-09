package com.pia.inventory.entity;

import com.pia.inventory.enums.CustomerType;
import com.pia.inventory.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "customer")
@Getter
@Setter
@NoArgsConstructor
public class Customer {

    //test test rahmani

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "first_name", nullable = false, length = 100)
    @NotBlank(message = "First name cannot be blank")
    @Size(min = 2, max = 100, message = "First name must be between 2 and 100 characters")
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    @NotBlank(message = "Last name cannot be blank")
    @Size(min = 2, max = 100, message = "Last name must be between 2 and 100 characters")
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Please provide a valid email address")
    private String email;

    @Column(name = "phone_number", nullable = false, unique = true, length = 11)
    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^[0-9]{10,11}$", message = "Phone number must be 10-11 digits")
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 20)
    @NotNull(message = "Gender must be selected")
    private Gender gender;

    @Column(name = "birth_date")
    @NotNull(message = "Birth date cannot be blank")
    @PastOrPresent(message = "Birth date cannot be in the future")
    private LocalDate birthDate;

    @Column(name = "city", length = 100)
    @NotBlank(message = "City cannot be blank")
    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    private String city;

    @Column(name = "district", length = 100)
    @NotBlank(message = "District cannot be blank")
    @Size(min = 2, max = 100, message = "District must be between 2 and 100 characters")
    private String district;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type", nullable = false, length = 20)
    @NotNull(message = "Customer type must be selected")
    private CustomerType customerType;

    @Column(name = "company_name", length = 150)
    @Size(max = 150, message = "Company name cannot exceed 150 characters")
    private String companyName;

    @Column(name = "registration_date", nullable = false, updatable = false)
    @NotNull(message = "Registration date cannot be blank")
    @PastOrPresent(message = "Registration date cannot be in the future")
    private LocalDate registrationDate;

    @Column(name = "is_active", nullable = false)
    @NotNull(message = "Active status must be specified")
    private Boolean isActive;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<CustomerInventory> customerInventories;
}
