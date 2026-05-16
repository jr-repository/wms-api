package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.Entity.InventoryMovement;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Enum.MovementType;
import com.bytecorener.wmsapi.Repository.InventoryMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class InventoryMovementWriter {
    private final InventoryMovementRepository inventoryMovementRepository;

    public void write(Product product, Warehouse warehouse, MovementType type, Integer quantity, String referenceNumber, String notes) {
        InventoryMovement movement = new InventoryMovement();
        movement.setProduct(product);
        movement.setWarehouse(warehouse);
        movement.setMovementType(type);
        movement.setQuantity(quantity);
        movement.setBalanceAfter(product.getQuantity());
        movement.setMovementDate(LocalDateTime.now());
        movement.setReferenceNumber(referenceNumber);
        movement.setNotes(notes);
        inventoryMovementRepository.save(movement);
    }
}
