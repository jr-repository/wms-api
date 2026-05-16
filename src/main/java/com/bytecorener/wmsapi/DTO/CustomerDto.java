package com.bytecorener.wmsapi.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDto {
    private Long id;

    @NotBlank
    private String name;

    private String phone;
    private String email;
    private String address;
}
