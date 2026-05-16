package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.SupplierDto;
import com.bytecorener.wmsapi.Entity.Supplier;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.SupplierRepository;
import com.bytecorener.wmsapi.Service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository supplierRepository;

    public List<SupplierDto> findAll() {
        return supplierRepository.findAll().stream().map(EntityMapper::toSupplierDto).toList();
    }

    public SupplierDto findById(Long id) {
        return EntityMapper.toSupplierDto(getSupplier(id));
    }

    public SupplierDto create(SupplierDto dto) {
        Supplier supplier = new Supplier();
        apply(supplier, dto);
        return EntityMapper.toSupplierDto(supplierRepository.save(supplier));
    }

    public SupplierDto update(Long id, SupplierDto dto) {
        Supplier supplier = getSupplier(id);
        apply(supplier, dto);
        return EntityMapper.toSupplierDto(supplierRepository.save(supplier));
    }

    public void delete(Long id) {
        supplierRepository.delete(getSupplier(id));
    }

    private void apply(Supplier supplier, SupplierDto dto) {
        supplier.setName(dto.getName());
        supplier.setPhone(dto.getPhone());
        supplier.setEmail(dto.getEmail());
        supplier.setAddress(dto.getAddress());
    }

    private Supplier getSupplier(Long id) {
        return supplierRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
    }
}
