package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.StockInDto;
import com.bytecorener.wmsapi.Service.StockInService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-ins")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
public class StockInController {
    private final StockInService stockInService;

    @GetMapping
    public ApiResponse<List<StockInDto>> findAll() {
        return ApiResponse.ok("Stock in records retrieved", stockInService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<StockInDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Stock in record retrieved", stockInService.findById(id));
    }

    @PostMapping
    public ApiResponse<StockInDto> create(@Valid @RequestBody StockInDto dto) {
        return ApiResponse.ok("Stock in created", stockInService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
    public ApiResponse<StockInDto> update(@PathVariable Long id, @Valid @RequestBody StockInDto dto) {
        return ApiResponse.ok("Stock in updated", stockInService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        stockInService.delete(id);
        return ApiResponse.ok("Stock in deleted", null);
    }
}
