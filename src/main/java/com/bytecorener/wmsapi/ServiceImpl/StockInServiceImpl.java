package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.StockInDto;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.StockIn;
import com.bytecorener.wmsapi.Entity.Supplier;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Enum.MovementType;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.ProductRepository;
import com.bytecorener.wmsapi.Repository.StockInRepository;
import com.bytecorener.wmsapi.Repository.SupplierRepository;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.StockInService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockInServiceImpl implements StockInService {
    private final StockInRepository stockInRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final SupplierRepository supplierRepository;
    private final InventoryMovementWriter movementWriter;

    public List<StockInDto> findAll() {
        return stockInRepository.findAll().stream().map(EntityMapper::toStockInDto).toList();
    }

    public StockInDto findById(Long id) {
        return EntityMapper.toStockInDto(getStockIn(id));
    }

    @Transactional
    public StockInDto create(StockInDto dto) {
        Product product = getProduct(dto.getProductId());
        Warehouse warehouse = getWarehouse(dto.getWarehouseId());
        Supplier supplier = dto.getSupplierId() == null ? null : supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        product.setQuantity(product.getQuantity() + dto.getQuantity());
        productRepository.save(product);

        StockIn stockIn = new StockIn();
        stockIn.setProduct(product);
        stockIn.setWarehouse(warehouse);
        stockIn.setSupplier(supplier);
        stockIn.setQuantity(dto.getQuantity());
        stockIn.setTransactionDate(dto.getTransactionDate());
        stockIn.setReferenceNumber(dto.getReferenceNumber());
        stockIn.setNotes(dto.getNotes());
        StockIn saved = stockInRepository.save(stockIn);
        movementWriter.write(product, warehouse, MovementType.STOCK_IN, dto.getQuantity(), dto.getReferenceNumber(), dto.getNotes());
        return EntityMapper.toStockInDto(saved);
    }

    public StockInDto update(Long id, StockInDto dto) {
        StockIn stockIn = getStockIn(id);
        stockIn.setTransactionDate(dto.getTransactionDate());
        stockIn.setReferenceNumber(dto.getReferenceNumber());
        stockIn.setNotes(dto.getNotes());
        return EntityMapper.toStockInDto(stockInRepository.save(stockIn));
    }

    public void delete(Long id) {
        stockInRepository.delete(getStockIn(id));
    }

    private StockIn getStockIn(Long id) {
        return stockInRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Stock in not found"));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private Warehouse getWarehouse(Long id) {
        return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
    }
}
