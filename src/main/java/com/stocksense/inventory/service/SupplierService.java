package com.stocksense.inventory.service;

import com.stocksense.inventory.dto.SupplierRequest;
import com.stocksense.inventory.dto.SupplierResponse;
import com.stocksense.inventory.exception.ConflictException;
import com.stocksense.inventory.exception.ResourceNotFoundException;
import com.stocksense.inventory.mapper.SupplierMapper;
import com.stocksense.inventory.model.Supplier;
import com.stocksense.inventory.repository.ProductRepository;
import com.stocksense.inventory.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;
    private final ProductRepository productRepository;

    public SupplierService(SupplierRepository supplierRepository , SupplierMapper supplierMapper , ProductRepository productRepository){
        this.supplierRepository = supplierRepository;
        this.supplierMapper = supplierMapper;
        this.productRepository = productRepository;
    }

    public List<SupplierResponse> getAllSuppliers(){
        return supplierRepository.findAll().stream().map(supplierMapper::toResponse).toList();
    }

    public SupplierResponse getById(Long id){
        return supplierMapper.toResponse(findSupplierOrThrow(id));
    }

    @Transactional
    public SupplierResponse createSupplier(SupplierRequest supplierRequest){
        String name = supplierRequest.name().trim();
        if(supplierRepository.existsByNameIgnoreCase(name)){
            throw new ConflictException("A supplier named '"+name+"' already exists");
        }
        return supplierMapper.toResponse(supplierRepository.save(supplierMapper.toEntity(supplierRequest)));
    }

    @Transactional
    public SupplierResponse updateSupplier(Long id , SupplierRequest supplierRequest){
        Supplier supplier = findSupplierOrThrow(id);
        String name = supplierRequest.name().trim();
        if (supplierRepository.existsByNameIgnoreCaseAndIdNot(name , id)){
            throw new ConflictException("A supplier named '"+name+"' already exists");
        }
        supplierMapper.updateEntity(supplier , supplierRequest);
        return supplierMapper.toResponse(supplier);
    }

    @Transactional
    public void deleteSupplier(Long id){
        Supplier supplier = findSupplierOrThrow(id);
        if (productRepository.existsBySuppliersId(id)){
            throw new ConflictException("Cannot delete supplier '"+supplier.getName()+"' because products still use it");
        }
        supplierRepository.delete(supplier);
    }

    public SupplierResponse getSupplierById(Long id){
        return supplierMapper.toResponse(findSupplierOrThrow(id));
    }

    private Supplier findSupplierOrThrow(Long id) {
        return supplierRepository.findById(id).
                                orElseThrow(() -> new ResourceNotFoundException("Supplier" , id));
    }

}
