package com.stocksense.inventory.controller;

import com.stocksense.inventory.dto.*;
import com.stocksense.inventory.service.ProductService;
import com.stocksense.inventory.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService supplierService;
    private final ProductService productService;
    SupplierController(SupplierService supplierService , ProductService productService){
        this.supplierService = supplierService;
        this.productService = productService;
    }


    @GetMapping
    public List<SupplierResponse> getAll(){
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public SupplierResponse getById(@PathVariable Long id){
        return supplierService.getSupplierById(id);
    }

    @PostMapping
    public ResponseEntity<SupplierResponse> create(@Valid @RequestBody SupplierRequest supplierRequest){
        SupplierResponse created = supplierService.createSupplier(supplierRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public SupplierResponse update(@PathVariable Long id , @Valid @RequestBody SupplierRequest supplierRequest){
        return supplierService.updateSupplier(id,supplierRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/products")
    public List<ProductResponse> productBySupplier(@PathVariable Long id){
        return productService.getProductsBySupplier(id);
    }

}
