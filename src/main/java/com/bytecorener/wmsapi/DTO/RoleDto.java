package com.bytecorener.wmsapi.DTO;

import com.bytecorener.wmsapi.Enum.RoleName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDto {
    private Long id;

    @NotNull
    private RoleName name;

    @NotBlank
    private String displayName;
}
