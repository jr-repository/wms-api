package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.StockOut;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOutRepository extends JpaRepository<StockOut, Long> {
}
