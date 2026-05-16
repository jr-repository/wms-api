package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.Role;
import com.bytecorener.wmsapi.Enum.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
