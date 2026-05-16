package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
