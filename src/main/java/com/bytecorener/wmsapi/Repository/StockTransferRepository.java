package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.StockTransfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockTransferRepository extends JpaRepository<StockTransfer, Long> {
}
