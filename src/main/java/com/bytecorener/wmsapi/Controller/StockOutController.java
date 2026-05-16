package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.StockOutDto;
import com.bytecorener.wmsapi.Service.StockOutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-outs")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
public class StockOutController {
    private final StockOutService stockOutService;

    @GetMapping
    public ApiResponse<List<StockOutDto>> findAll() {
        return ApiResponse.ok("Stock out records retrieved", stockOutService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<StockOutDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Stock out record retrieved", stockOutService.findById(id));
    }

    @PostMapping
    public ApiResponse<StockOutDto> create(@Valid @RequestBody StockOutDto dto) {
        return ApiResponse.ok("Stock out created", stockOutService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
    public ApiResponse<StockOutDto> update(@PathVariable Long id, @Valid @RequestBody StockOutDto dto) {
        return ApiResponse.ok("Stock out updated", stockOutService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        stockOutService.delete(id);
        return ApiResponse.ok("Stock out deleted", null);
    }
}
