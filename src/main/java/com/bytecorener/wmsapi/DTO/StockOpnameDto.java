package com.bytecorener.wmsapi.DTO;

import com.bytecorener.wmsapi.Enum.OpnameStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StockOpnameDto {
    private Long id;

    @NotNull
    private Long productId;
    private String productName;

    @NotNull
    private Long warehouseId;
    private String warehouseName;

    @Min(0)
    private Integer systemQuantity;

    @Min(0)
    private Integer physicalQuantity;

    private OpnameStatus status;

    @NotNull
    private LocalDate opnameDate;

    private String notes;
}
