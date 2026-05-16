package com.bytecorener.wmsapi.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StockTransferDto {
    private Long id;

    @NotNull
    private Long productId;
    private String productName;

    @NotNull
    private Long fromWarehouseId;
    private String fromWarehouseName;

    @NotNull
    private Long toWarehouseId;
    private String toWarehouseName;

    @Min(1)
    private Integer quantity;

    @NotNull
    private LocalDate transactionDate;

    private String referenceNumber;
    private String notes;
}
