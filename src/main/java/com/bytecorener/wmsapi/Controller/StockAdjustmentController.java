package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.StockAdjustmentDto;
import com.bytecorener.wmsapi.Service.StockAdjustmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-adjustments")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
public class StockAdjustmentController {
    private final StockAdjustmentService stockAdjustmentService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<List<StockAdjustmentDto>> findAll() {
        return ApiResponse.ok("Stock adjustment records retrieved", stockAdjustmentService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<StockAdjustmentDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Stock adjustment record retrieved", stockAdjustmentService.findById(id));
    }

    @PostMapping
    public ApiResponse<StockAdjustmentDto> create(@Valid @RequestBody StockAdjustmentDto dto) {
        return ApiResponse.ok("Stock adjustment created", stockAdjustmentService.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<StockAdjustmentDto> update(@PathVariable Long id, @Valid @RequestBody StockAdjustmentDto dto) {
        return ApiResponse.ok("Stock adjustment updated", stockAdjustmentService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        stockAdjustmentService.delete(id);
        return ApiResponse.ok("Stock adjustment deleted", null);
    }
}
