package com.bytecorener.wmsapi.Helper;

import com.bytecorener.wmsapi.DTO.*;
import com.bytecorener.wmsapi.Entity.*;

public class EntityMapper {
    private EntityMapper() {
    }

    public static RoleDto toRoleDto(Role role) {
        RoleDto dto = new RoleDto();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setDisplayName(role.getDisplayName());
        return dto;
    }

    public static UserDto toUserDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setActive(user.getActive());
        dto.setRoleId(user.getRole().getId());
        dto.setRoleName(user.getRole().getName().name());
        return dto;
    }

    public static WarehouseDto toWarehouseDto(Warehouse warehouse) {
        WarehouseDto dto = new WarehouseDto();
        dto.setId(warehouse.getId());
        dto.setCode(warehouse.getCode());
        dto.setName(warehouse.getName());
        dto.setAddress(warehouse.getAddress());
        dto.setManagerName(warehouse.getManagerName());
        dto.setActive(warehouse.getActive());
        return dto;
    }

    public static CategoryDto toCategoryDto(Category category) {
        CategoryDto dto = new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }

    public static SupplierDto toSupplierDto(Supplier supplier) {
        SupplierDto dto = new SupplierDto();
        dto.setId(supplier.getId());
        dto.setName(supplier.getName());
        dto.setPhone(supplier.getPhone());
        dto.setEmail(supplier.getEmail());
        dto.setAddress(supplier.getAddress());
        return dto;
    }

    public static CustomerDto toCustomerDto(Customer customer) {
        CustomerDto dto = new CustomerDto();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setPhone(customer.getPhone());
        dto.setEmail(customer.getEmail());
        dto.setAddress(customer.getAddress());
        return dto;
    }

    public static ProductDto toProductDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setSku(product.getSku());
        dto.setName(product.getName());
        dto.setCategoryId(product.getCategory().getId());
        dto.setCategoryName(product.getCategory().getName());
        dto.setWarehouseId(product.getWarehouse().getId());
        dto.setWarehouseName(product.getWarehouse().getName());
        dto.setQuantity(product.getQuantity());
        dto.setMinimumStock(product.getMinimumStock());
        dto.setPrice(product.getPrice());
        return dto;
    }

    public static StockInDto toStockInDto(StockIn stockIn) {
        StockInDto dto = new StockInDto();
        dto.setId(stockIn.getId());
        dto.setProductId(stockIn.getProduct().getId());
        dto.setProductName(stockIn.getProduct().getName());
        dto.setWarehouseId(stockIn.getWarehouse().getId());
        dto.setWarehouseName(stockIn.getWarehouse().getName());
        dto.setSupplierId(stockIn.getSupplier() == null ? null : stockIn.getSupplier().getId());
        dto.setSupplierName(stockIn.getSupplier() == null ? null : stockIn.getSupplier().getName());
        dto.setQuantity(stockIn.getQuantity());
        dto.setTransactionDate(stockIn.getTransactionDate());
        dto.setReferenceNumber(stockIn.getReferenceNumber());
        dto.setNotes(stockIn.getNotes());
        return dto;
    }

    public static StockOutDto toStockOutDto(StockOut stockOut) {
        StockOutDto dto = new StockOutDto();
        dto.setId(stockOut.getId());
        dto.setProductId(stockOut.getProduct().getId());
        dto.setProductName(stockOut.getProduct().getName());
        dto.setWarehouseId(stockOut.getWarehouse().getId());
        dto.setWarehouseName(stockOut.getWarehouse().getName());
        dto.setCustomerId(stockOut.getCustomer() == null ? null : stockOut.getCustomer().getId());
        dto.setCustomerName(stockOut.getCustomer() == null ? null : stockOut.getCustomer().getName());
        dto.setQuantity(stockOut.getQuantity());
        dto.setTransactionDate(stockOut.getTransactionDate());
        dto.setReferenceNumber(stockOut.getReferenceNumber());
        dto.setNotes(stockOut.getNotes());
        return dto;
    }

    public static StockTransferDto toStockTransferDto(StockTransfer stockTransfer) {
        StockTransferDto dto = new StockTransferDto();
        dto.setId(stockTransfer.getId());
        dto.setProductId(stockTransfer.getProduct().getId());
        dto.setProductName(stockTransfer.getProduct().getName());
        dto.setFromWarehouseId(stockTransfer.getFromWarehouse().getId());
        dto.setFromWarehouseName(stockTransfer.getFromWarehouse().getName());
        dto.setToWarehouseId(stockTransfer.getToWarehouse().getId());
        dto.setToWarehouseName(stockTransfer.getToWarehouse().getName());
        dto.setQuantity(stockTransfer.getQuantity());
        dto.setTransactionDate(stockTransfer.getTransactionDate());
        dto.setReferenceNumber(stockTransfer.getReferenceNumber());
        dto.setNotes(stockTransfer.getNotes());
        return dto;
    }

    public static StockAdjustmentDto toStockAdjustmentDto(StockAdjustment stockAdjustment) {
        StockAdjustmentDto dto = new StockAdjustmentDto();
        dto.setId(stockAdjustment.getId());
        dto.setProductId(stockAdjustment.getProduct().getId());
        dto.setProductName(stockAdjustment.getProduct().getName());
        dto.setWarehouseId(stockAdjustment.getWarehouse().getId());
        dto.setWarehouseName(stockAdjustment.getWarehouse().getName());
        dto.setAdjustmentType(stockAdjustment.getAdjustmentType());
        dto.setQuantity(stockAdjustment.getQuantity());
        dto.setTransactionDate(stockAdjustment.getTransactionDate());
        dto.setReason(stockAdjustment.getReason());
        return dto;
    }

    public static StockOpnameDto toStockOpnameDto(StockOpname stockOpname) {
        StockOpnameDto dto = new StockOpnameDto();
        dto.setId(stockOpname.getId());
        dto.setProductId(stockOpname.getProduct().getId());
        dto.setProductName(stockOpname.getProduct().getName());
        dto.setWarehouseId(stockOpname.getWarehouse().getId());
        dto.setWarehouseName(stockOpname.getWarehouse().getName());
        dto.setSystemQuantity(stockOpname.getSystemQuantity());
        dto.setPhysicalQuantity(stockOpname.getPhysicalQuantity());
        dto.setStatus(stockOpname.getStatus());
        dto.setOpnameDate(stockOpname.getOpnameDate());
        dto.setNotes(stockOpname.getNotes());
        return dto;
    }

    public static InventoryMovementDto toInventoryMovementDto(InventoryMovement movement) {
        InventoryMovementDto dto = new InventoryMovementDto();
        dto.setId(movement.getId());
        dto.setProductId(movement.getProduct().getId());
        dto.setProductName(movement.getProduct().getName());
        dto.setWarehouseId(movement.getWarehouse().getId());
        dto.setWarehouseName(movement.getWarehouse().getName());
        dto.setMovementType(movement.getMovementType());
        dto.setQuantity(movement.getQuantity());
        dto.setBalanceAfter(movement.getBalanceAfter());
        dto.setMovementDate(movement.getMovementDate());
        dto.setReferenceNumber(movement.getReferenceNumber());
        dto.setNotes(movement.getNotes());
        return dto;
    }
}
