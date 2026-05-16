package com.bytecorener.wmsapi.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DashboardSummaryDto {
    private long totalProducts;
    private long totalWarehouses;
    private long totalSuppliers;
    private long totalCustomers;
    private long lowStockProducts;
    private long inventoryMovements;
}
