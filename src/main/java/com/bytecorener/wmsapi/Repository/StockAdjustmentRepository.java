package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.StockAdjustment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockAdjustmentRepository extends JpaRepository<StockAdjustment, Long> {
}
