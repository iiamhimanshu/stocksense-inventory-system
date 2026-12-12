package com.stocksense.inventory.dto;

import com.stocksense.inventory.model.Supplier;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse (
        Long id ,
        String name ,
        BigDecimal price ,
        int quantity ,
        Long categoryId,
        String categoryName,
        List<SupplierSummary> suppliers)
{}
