package com.bytecorener.wmsapi.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StockOutDto {
    private Long id;

    @NotNull
    private Long productId;
    private String productName;

    @NotNull
    private Long warehouseId;
    private String warehouseName;

    private Long customerId;
    private String customerName;

    @Min(1)
    private Integer quantity;

    @NotNull
    private LocalDate transactionDate;

    private String referenceNumber;
    private String notes;
}
