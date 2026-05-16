package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.DashboardSummaryDto;
import com.bytecorener.wmsapi.Repository.*;
import com.bytecorener.wmsapi.Service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final SupplierRepository supplierRepository;
    private final CustomerRepository customerRepository;
    private final InventoryMovementRepository inventoryMovementRepository;

    public DashboardSummaryDto getSummary() {
        return new DashboardSummaryDto(
                productRepository.count(),
                warehouseRepository.count(),
                supplierRepository.count(),
                customerRepository.count(),
                productRepository.findLowStockProducts().size(),
                inventoryMovementRepository.count()
        );
    }
}
