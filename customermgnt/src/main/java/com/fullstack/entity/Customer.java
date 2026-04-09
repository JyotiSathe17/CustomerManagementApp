package com.fullstack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "CUSTOMER")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long custId;

    @Size(min = 2, message = "Customer Name should be at least 2 characters")
    private String custName;

    @NotNull(message = "Customer name should not be null")
    private String custAddress;

    @Range(min = 1000000000, max = 9999999999L, message = "Customer Contact Number must be 10 Digit")
    private long custContactNumber;

    @Email(message = "Email ID Must be valid")
    private String custEmailId;

    @Size(min = 4, message = "Password should be at least 4 characters")
    private String custPassword;


}
