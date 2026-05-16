package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.StockTransferDto;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.StockTransfer;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Enum.MovementType;
import com.bytecorener.wmsapi.Exception.BadRequestException;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.ProductRepository;
import com.bytecorener.wmsapi.Repository.StockTransferRepository;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.StockTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockTransferServiceImpl implements StockTransferService {
    private final StockTransferRepository stockTransferRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InventoryMovementWriter movementWriter;

    public List<StockTransferDto> findAll() {
        return stockTransferRepository.findAll().stream().map(EntityMapper::toStockTransferDto).toList();
    }

    public StockTransferDto findById(Long id) {
        return EntityMapper.toStockTransferDto(getTransfer(id));
    }

    @Transactional
    public StockTransferDto create(StockTransferDto dto) {
        Product product = getProduct(dto.getProductId());
        if (product.getQuantity() < dto.getQuantity()) {
            throw new BadRequestException("Insufficient stock");
        }
        Warehouse fromWarehouse = getWarehouse(dto.getFromWarehouseId());
        Warehouse toWarehouse = getWarehouse(dto.getToWarehouseId());
        product.setWarehouse(toWarehouse);
        productRepository.save(product);

        StockTransfer transfer = new StockTransfer();
        transfer.setProduct(product);
        transfer.setFromWarehouse(fromWarehouse);
        transfer.setToWarehouse(toWarehouse);
        transfer.setQuantity(dto.getQuantity());
        transfer.setTransactionDate(dto.getTransactionDate());
        transfer.setReferenceNumber(dto.getReferenceNumber());
        transfer.setNotes(dto.getNotes());
        StockTransfer saved = stockTransferRepository.save(transfer);
        movementWriter.write(product, fromWarehouse, MovementType.TRANSFER_OUT, -dto.getQuantity(), dto.getReferenceNumber(), dto.getNotes());
        movementWriter.write(product, toWarehouse, MovementType.TRANSFER_IN, dto.getQuantity(), dto.getReferenceNumber(), dto.getNotes());
        return EntityMapper.toStockTransferDto(saved);
    }

    public StockTransferDto update(Long id, StockTransferDto dto) {
        StockTransfer transfer = getTransfer(id);
        transfer.setTransactionDate(dto.getTransactionDate());
        transfer.setReferenceNumber(dto.getReferenceNumber());
        transfer.setNotes(dto.getNotes());
        return EntityMapper.toStockTransferDto(stockTransferRepository.save(transfer));
    }

    public void delete(Long id) {
        stockTransferRepository.delete(getTransfer(id));
    }

    private StockTransfer getTransfer(Long id) {
        return stockTransferRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Stock transfer not found"));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private Warehouse getWarehouse(Long id) {
        return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
    }
}
