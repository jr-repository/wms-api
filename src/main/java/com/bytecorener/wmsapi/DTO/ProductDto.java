package com.bytecorener.wmsapi.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductDto {
    private Long id;

    @NotBlank
    private String sku;

    @NotBlank
    private String name;

    @NotNull
    private Long categoryId;
    private String categoryName;

    @NotNull
    private Long warehouseId;
    private String warehouseName;

    @Min(0)
    private Integer quantity;

    @Min(0)
    private Integer minimumStock;

    @NotNull
    private BigDecimal price;
}
