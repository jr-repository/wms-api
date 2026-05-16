package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.ProductDto;
import com.bytecorener.wmsapi.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/low-stock")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
public class LowStockAlertController {
    private final ProductService productService;

    @GetMapping
    public ApiResponse<List<ProductDto>> findLowStock() {
        return ApiResponse.ok("Low stock products retrieved", productService.findLowStock());
    }
}
