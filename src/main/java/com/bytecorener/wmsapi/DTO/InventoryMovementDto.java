package com.bytecorener.wmsapi.DTO;

import com.bytecorener.wmsapi.Enum.MovementType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class InventoryMovementDto {
    private Long id;
    private Long productId;
    private String productName;
    private Long warehouseId;
    private String warehouseName;
    private MovementType movementType;
    private Integer quantity;
    private Integer balanceAfter;
    private LocalDateTime movementDate;
    private String referenceNumber;
    private String notes;
}
