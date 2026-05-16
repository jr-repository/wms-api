package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.RoleDto;
import com.bytecorener.wmsapi.Entity.Role;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.RoleRepository;
import com.bytecorener.wmsapi.Service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;

    public List<RoleDto> findAll() {
        return roleRepository.findAll().stream().map(EntityMapper::toRoleDto).toList();
    }

    public RoleDto findById(Long id) {
        return EntityMapper.toRoleDto(getRole(id));
    }

    public RoleDto create(RoleDto dto) {
        Role role = new Role();
        role.setName(dto.getName());
        role.setDisplayName(dto.getDisplayName());
        return EntityMapper.toRoleDto(roleRepository.save(role));
    }

    public RoleDto update(Long id, RoleDto dto) {
        Role role = getRole(id);
        role.setName(dto.getName());
        role.setDisplayName(dto.getDisplayName());
        return EntityMapper.toRoleDto(roleRepository.save(role));
    }

    public void delete(Long id) {
        roleRepository.delete(getRole(id));
    }

    private Role getRole(Long id) {
        return roleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Role not found"));
    }
}
