package com.stocksense.inventory.mapper;

import com.stocksense.inventory.dto.SupplierRequest;
import com.stocksense.inventory.dto.SupplierResponse;
import com.stocksense.inventory.model.Supplier;
import org.springframework.stereotype.Component;

@Component
public class SupplierMapper {

    public Supplier toEntity(SupplierRequest request){
        Supplier supplier = new Supplier();
        updateEntity(supplier , request);
        return supplier;
    }

    public void updateEntity(Supplier supplier, SupplierRequest request) {
        supplier.setName(request.name().trim());
        supplier.setEmail(request.email().trim());
        supplier.setPhone(request.phone().trim());
    }

    public SupplierResponse toResponse(Supplier supplier){
        return new SupplierResponse(supplier.getId(), supplier.getName() ,supplier.getEmail() , supplier.getPhone());
    }
}
