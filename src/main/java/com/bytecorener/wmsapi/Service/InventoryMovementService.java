package com.bytecorener.wmsapi.Service;

import com.bytecorener.wmsapi.DTO.InventoryMovementDto;

import java.util.List;

public interface InventoryMovementService {
    List<InventoryMovementDto> findAll();
    List<InventoryMovementDto> findByProduct(Long productId);
}
