package com.bytecorener.wmsapi.Service;

import com.bytecorener.wmsapi.DTO.AuthRequestDto;
import com.bytecorener.wmsapi.DTO.AuthResponseDto;

public interface AuthService {
    AuthResponseDto login(AuthRequestDto request);
}
