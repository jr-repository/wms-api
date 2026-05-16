package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.InventoryMovementDto;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.InventoryMovementRepository;
import com.bytecorener.wmsapi.Service.InventoryMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryMovementServiceImpl implements InventoryMovementService {
    private final InventoryMovementRepository inventoryMovementRepository;

    public List<InventoryMovementDto> findAll() {
        return inventoryMovementRepository.findAll().stream().map(EntityMapper::toInventoryMovementDto).toList();
    }

    public List<InventoryMovementDto> findByProduct(Long productId) {
        return inventoryMovementRepository.findByProductIdOrderByMovementDateDesc(productId)
                .stream().map(EntityMapper::toInventoryMovementDto).toList();
    }
}
