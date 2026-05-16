package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.StockIn;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockInRepository extends JpaRepository<StockIn, Long> {
}
