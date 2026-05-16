package com.bytecorener.wmsapi.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WarehouseDto {
    private Long id;

    @NotBlank
    private String code;

    @NotBlank
    private String name;

    private String address;
    private String managerName;
    private Boolean active;
}
