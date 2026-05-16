package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.StockTransferDto;
import com.bytecorener.wmsapi.Service.StockTransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-transfers")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
public class StockTransferController {
    private final StockTransferService stockTransferService;

    @GetMapping
    public ApiResponse<List<StockTransferDto>> findAll() {
        return ApiResponse.ok("Stock transfer records retrieved", stockTransferService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<StockTransferDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Stock transfer record retrieved", stockTransferService.findById(id));
    }

    @PostMapping
    public ApiResponse<StockTransferDto> create(@Valid @RequestBody StockTransferDto dto) {
        return ApiResponse.ok("Stock transfer created", stockTransferService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
    public ApiResponse<StockTransferDto> update(@PathVariable Long id, @Valid @RequestBody StockTransferDto dto) {
        return ApiResponse.ok("Stock transfer updated", stockTransferService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        stockTransferService.delete(id);
        return ApiResponse.ok("Stock transfer deleted", null);
    }
}
