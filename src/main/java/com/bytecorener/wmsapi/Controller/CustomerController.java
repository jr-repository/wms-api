package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.CustomerDto;
import com.bytecorener.wmsapi.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER')")
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<List<CustomerDto>> findAll() {
        return ApiResponse.ok("Customers retrieved", customerService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
    public ApiResponse<CustomerDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Customer retrieved", customerService.findById(id));
    }

    @PostMapping
    public ApiResponse<CustomerDto> create(@Valid @RequestBody CustomerDto dto) {
        return ApiResponse.ok("Customer created", customerService.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<CustomerDto> update(@PathVariable Long id, @Valid @RequestBody CustomerDto dto) {
        return ApiResponse.ok("Customer updated", customerService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ApiResponse.ok("Customer deleted", null);
    }
}
