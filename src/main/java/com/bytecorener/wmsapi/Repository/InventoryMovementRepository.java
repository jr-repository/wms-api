package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.InventoryMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryMovementRepository extends JpaRepository<InventoryMovement, Long> {
    List<InventoryMovement> findByProductIdOrderByMovementDateDesc(Long productId);
}
