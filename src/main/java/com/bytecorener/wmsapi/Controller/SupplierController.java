package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.SupplierDto;
import com.bytecorener.wmsapi.Service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
public class SupplierController {
    private final SupplierService supplierService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<List<SupplierDto>> findAll() {
        return ApiResponse.ok("Suppliers retrieved", supplierService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<SupplierDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Supplier retrieved", supplierService.findById(id));
    }

    @PostMapping
    public ApiResponse<SupplierDto> create(@Valid @RequestBody SupplierDto dto) {
        return ApiResponse.ok("Supplier created", supplierService.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<SupplierDto> update(@PathVariable Long id, @Valid @RequestBody SupplierDto dto) {
        return ApiResponse.ok("Supplier updated", supplierService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        supplierService.delete(id);
        return ApiResponse.ok("Supplier deleted", null);
    }
}
