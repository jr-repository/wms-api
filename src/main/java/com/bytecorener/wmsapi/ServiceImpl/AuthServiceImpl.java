package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.AuthRequestDto;
import com.bytecorener.wmsapi.DTO.AuthResponseDto;
import com.bytecorener.wmsapi.Entity.User;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.UserRepository;
import com.bytecorener.wmsapi.Security.JwtTokenProvider;
import com.bytecorener.wmsapi.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;

    @Override
    public AuthResponseDto login(AuthRequestDto request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        String token = jwtTokenProvider.generateToken(authentication);
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return new AuthResponseDto(token, "Bearer", EntityMapper.toUserDto(user));
    }
}
