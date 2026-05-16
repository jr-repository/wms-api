package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.InventoryMovementDto;
import com.bytecorener.wmsapi.Service.InventoryMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory-movements")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
public class InventoryMovementController {
    private final InventoryMovementService inventoryMovementService;

    @GetMapping
    public ApiResponse<List<InventoryMovementDto>> findAll() {
        return ApiResponse.ok("Inventory movements retrieved", inventoryMovementService.findAll());
    }

    @GetMapping("/product/{productId}")
    public ApiResponse<List<InventoryMovementDto>> findByProduct(@PathVariable Long productId) {
        return ApiResponse.ok("Product movements retrieved", inventoryMovementService.findByProduct(productId));
    }
}
