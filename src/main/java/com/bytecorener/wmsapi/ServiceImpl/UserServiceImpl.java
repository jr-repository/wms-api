package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.UserDto;
import com.bytecorener.wmsapi.Entity.Role;
import com.bytecorener.wmsapi.Entity.User;
import com.bytecorener.wmsapi.Exception.BadRequestException;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.RoleRepository;
import com.bytecorener.wmsapi.Repository.UserRepository;
import com.bytecorener.wmsapi.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserDto> findAll() {
        return userRepository.findAll().stream().map(EntityMapper::toUserDto).toList();
    }

    public UserDto findById(Long id) {
        return EntityMapper.toUserDto(getUser(id));
    }

    public UserDto create(UserDto dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
        User user = new User();
        apply(user, dto);
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        return EntityMapper.toUserDto(userRepository.save(user));
    }

    public UserDto update(Long id, UserDto dto) {
        User user = getUser(id);
        apply(user, dto);
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        return EntityMapper.toUserDto(userRepository.save(user));
    }

    public void delete(Long id) {
        userRepository.delete(getUser(id));
    }

    private void apply(User user, UserDto dto) {
        Role role = roleRepository.findById(dto.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        user.setFullName(dto.getFullName());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setActive(dto.getActive() == null || dto.getActive());
        user.setRole(role);
    }

    private User getUser(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
