package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.WarehouseDto;
import com.bytecorener.wmsapi.Service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
public class WarehouseController {
    private final WarehouseService warehouseService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<List<WarehouseDto>> findAll() {
        return ApiResponse.ok("Warehouses retrieved", warehouseService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<WarehouseDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Warehouse retrieved", warehouseService.findById(id));
    }

    @PostMapping
    public ApiResponse<WarehouseDto> create(@Valid @RequestBody WarehouseDto dto) {
        return ApiResponse.ok("Warehouse created", warehouseService.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<WarehouseDto> update(@PathVariable Long id, @Valid @RequestBody WarehouseDto dto) {
        return ApiResponse.ok("Warehouse updated", warehouseService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        warehouseService.delete(id);
        return ApiResponse.ok("Warehouse deleted", null);
    }
}
