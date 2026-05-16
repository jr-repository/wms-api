package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.StockAdjustmentDto;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.StockAdjustment;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Enum.AdjustmentType;
import com.bytecorener.wmsapi.Enum.MovementType;
import com.bytecorener.wmsapi.Exception.BadRequestException;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.ProductRepository;
import com.bytecorener.wmsapi.Repository.StockAdjustmentRepository;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.StockAdjustmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockAdjustmentServiceImpl implements StockAdjustmentService {
    private final StockAdjustmentRepository stockAdjustmentRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InventoryMovementWriter movementWriter;

    public List<StockAdjustmentDto> findAll() {
        return stockAdjustmentRepository.findAll().stream().map(EntityMapper::toStockAdjustmentDto).toList();
    }

    public StockAdjustmentDto findById(Long id) {
        return EntityMapper.toStockAdjustmentDto(getAdjustment(id));
    }

    @Transactional
    public StockAdjustmentDto create(StockAdjustmentDto dto) {
        Product product = getProduct(dto.getProductId());
        Warehouse warehouse = getWarehouse(dto.getWarehouseId());
        int change = dto.getAdjustmentType() == AdjustmentType.INCREASE ? dto.getQuantity() : -dto.getQuantity();
        if (product.getQuantity() + change < 0) {
            throw new BadRequestException("Adjustment causes negative stock");
        }
        product.setQuantity(product.getQuantity() + change);
        productRepository.save(product);

        StockAdjustment adjustment = new StockAdjustment();
        adjustment.setProduct(product);
        adjustment.setWarehouse(warehouse);
        adjustment.setAdjustmentType(dto.getAdjustmentType());
        adjustment.setQuantity(dto.getQuantity());
        adjustment.setTransactionDate(dto.getTransactionDate());
        adjustment.setReason(dto.getReason());
        StockAdjustment saved = stockAdjustmentRepository.save(adjustment);
        movementWriter.write(product, warehouse, MovementType.ADJUSTMENT, change, null, dto.getReason());
        return EntityMapper.toStockAdjustmentDto(saved);
    }

    public StockAdjustmentDto update(Long id, StockAdjustmentDto dto) {
        StockAdjustment adjustment = getAdjustment(id);
        adjustment.setTransactionDate(dto.getTransactionDate());
        adjustment.setReason(dto.getReason());
        return EntityMapper.toStockAdjustmentDto(stockAdjustmentRepository.save(adjustment));
    }

    public void delete(Long id) {
        stockAdjustmentRepository.delete(getAdjustment(id));
    }

    private StockAdjustment getAdjustment(Long id) {
        return stockAdjustmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Stock adjustment not found"));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private Warehouse getWarehouse(Long id) {
        return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
    }
}
