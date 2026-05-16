package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.StockOutDto;
import com.bytecorener.wmsapi.Entity.Customer;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.StockOut;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Enum.MovementType;
import com.bytecorener.wmsapi.Exception.BadRequestException;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.CustomerRepository;
import com.bytecorener.wmsapi.Repository.ProductRepository;
import com.bytecorener.wmsapi.Repository.StockOutRepository;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.StockOutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockOutServiceImpl implements StockOutService {
    private final StockOutRepository stockOutRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final CustomerRepository customerRepository;
    private final InventoryMovementWriter movementWriter;

    public List<StockOutDto> findAll() {
        return stockOutRepository.findAll().stream().map(EntityMapper::toStockOutDto).toList();
    }

    public StockOutDto findById(Long id) {
        return EntityMapper.toStockOutDto(getStockOut(id));
    }

    @Transactional
    public StockOutDto create(StockOutDto dto) {
        Product product = getProduct(dto.getProductId());
        if (product.getQuantity() < dto.getQuantity()) {
            throw new BadRequestException("Insufficient stock");
        }
        Warehouse warehouse = getWarehouse(dto.getWarehouseId());
        Customer customer = dto.getCustomerId() == null ? null : customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        product.setQuantity(product.getQuantity() - dto.getQuantity());
        productRepository.save(product);

        StockOut stockOut = new StockOut();
        stockOut.setProduct(product);
        stockOut.setWarehouse(warehouse);
        stockOut.setCustomer(customer);
        stockOut.setQuantity(dto.getQuantity());
        stockOut.setTransactionDate(dto.getTransactionDate());
        stockOut.setReferenceNumber(dto.getReferenceNumber());
        stockOut.setNotes(dto.getNotes());
        StockOut saved = stockOutRepository.save(stockOut);
        movementWriter.write(product, warehouse, MovementType.STOCK_OUT, -dto.getQuantity(), dto.getReferenceNumber(), dto.getNotes());
        return EntityMapper.toStockOutDto(saved);
    }

    public StockOutDto update(Long id, StockOutDto dto) {
        StockOut stockOut = getStockOut(id);
        stockOut.setTransactionDate(dto.getTransactionDate());
        stockOut.setReferenceNumber(dto.getReferenceNumber());
        stockOut.setNotes(dto.getNotes());
        return EntityMapper.toStockOutDto(stockOutRepository.save(stockOut));
    }

    public void delete(Long id) {
        stockOutRepository.delete(getStockOut(id));
    }

    private StockOut getStockOut(Long id) {
        return stockOutRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Stock out not found"));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private Warehouse getWarehouse(Long id) {
        return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
    }
}
