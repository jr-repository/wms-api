package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.RoleDto;
import com.bytecorener.wmsapi.Service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class RoleController {
    private final RoleService roleService;

    @GetMapping
    public ApiResponse<List<RoleDto>> findAll() {
        return ApiResponse.ok("Roles retrieved", roleService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<RoleDto> findById(@PathVariable Long id) {
        return ApiResponse.ok("Role retrieved", roleService.findById(id));
    }

    @PostMapping
    public ApiResponse<RoleDto> create(@Valid @RequestBody RoleDto dto) {
        return ApiResponse.ok("Role created", roleService.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<RoleDto> update(@PathVariable Long id, @Valid @RequestBody RoleDto dto) {
        return ApiResponse.ok("Role updated", roleService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        roleService.delete(id);
        return ApiResponse.ok("Role deleted", null);
    }
}
