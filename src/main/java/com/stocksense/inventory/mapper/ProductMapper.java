package com.stocksense.inventory.mapper;

import com.stocksense.inventory.dto.ProductRequest;
import com.stocksense.inventory.dto.ProductResponse;
import com.stocksense.inventory.dto.SupplierSummary;
import com.stocksense.inventory.model.Category;
import com.stocksense.inventory.model.Product;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request){
        Product product = new Product();
        updateEntity(product,request);
        return product;
    }

    public void updateEntity(Product product , ProductRequest request){
        product.setName(request.name().trim());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
    }

    public ProductResponse toResponse(Product product){
        Category category = product.getCategory();
        List<SupplierSummary> suppliers = product.getSuppliers().stream()
                                            .map(s -> new SupplierSummary(s.getId() , s.getName()))
                                            .sorted(Comparator.comparing(SupplierSummary::name))
                                            .toList();
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                category != null ? category.getId() : null,
                category != null ? category.getName() : null,
                suppliers
        );
    }
}
