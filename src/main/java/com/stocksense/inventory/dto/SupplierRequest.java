package com.stocksense.inventory.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SupplierRequest(

        @NotBlank(message = "Name is required")
        @Size(max = 100 , message = "Name must be at most 100 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 100 , message = "Email must be at most 100 characters")
        String email,

        @Pattern(regexp = "^[0-9+()\\- ]{7,20}$" , message = "Phone must be 7 to 20 digits or symbol (+,-,parentheses)")
        String phone
) { }
