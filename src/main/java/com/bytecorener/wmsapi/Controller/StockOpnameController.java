package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.StockOpnameDto;
import com.bytecorener.wmsapi.Service.StockOpnameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-opnames")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
public class StockOpnameController {
    private final StockOpnameService stockOpnameService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<List<StockOpnameDto>> findAll() {
        return ApiResponse.ok("Stock opname records retrieved", stockOpnameService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<StockOpnameDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Stock opname record retrieved", stockOpnameService.findById(id));
    }

    @PostMapping
    public ApiResponse<StockOpnameDto> create(@Valid @RequestBody StockOpnameDto dto) {
        return ApiResponse.ok("Stock opname created", stockOpnameService.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<StockOpnameDto> update(@PathVariable Long id, @Valid @RequestBody StockOpnameDto dto) {
        return ApiResponse.ok("Stock opname updated", stockOpnameService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        stockOpnameService.delete(id);
        return ApiResponse.ok("Stock opname deleted", null);
    }
}
