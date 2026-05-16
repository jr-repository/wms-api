package com.bytecorener.wmsapi.DTO;

import com.bytecorener.wmsapi.Enum.AdjustmentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StockAdjustmentDto {
    private Long id;

    @NotNull
    private Long productId;
    private String productName;

    @NotNull
    private Long warehouseId;
    private String warehouseName;

    @NotNull
    private AdjustmentType adjustmentType;

    @Min(1)
    private Integer quantity;

    @NotNull
    private LocalDate transactionDate;

    private String reason;
}
