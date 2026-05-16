package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.StockOpnameDto;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.StockOpname;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Enum.MovementType;
import com.bytecorener.wmsapi.Enum.OpnameStatus;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.ProductRepository;
import com.bytecorener.wmsapi.Repository.StockOpnameRepository;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.StockOpnameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockOpnameServiceImpl implements StockOpnameService {
    private final StockOpnameRepository stockOpnameRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InventoryMovementWriter movementWriter;

    public List<StockOpnameDto> findAll() {
        return stockOpnameRepository.findAll().stream().map(EntityMapper::toStockOpnameDto).toList();
    }

    public StockOpnameDto findById(Long id) {
        return EntityMapper.toStockOpnameDto(getOpname(id));
    }

    @Transactional
    public StockOpnameDto create(StockOpnameDto dto) {
        Product product = getProduct(dto.getProductId());
        Warehouse warehouse = getWarehouse(dto.getWarehouseId());
        int systemQuantity = product.getQuantity();
        int physicalQuantity = dto.getPhysicalQuantity();
        int difference = physicalQuantity - systemQuantity;
        product.setQuantity(physicalQuantity);
        productRepository.save(product);

        StockOpname opname = new StockOpname();
        opname.setProduct(product);
        opname.setWarehouse(warehouse);
        opname.setSystemQuantity(systemQuantity);
        opname.setPhysicalQuantity(physicalQuantity);
        opname.setStatus(resolveStatus(difference));
        opname.setOpnameDate(dto.getOpnameDate());
        opname.setNotes(dto.getNotes());
        StockOpname saved = stockOpnameRepository.save(opname);
        movementWriter.write(product, warehouse, MovementType.OPNAME, difference, null, dto.getNotes());
        return EntityMapper.toStockOpnameDto(saved);
    }

    public StockOpnameDto update(Long id, StockOpnameDto dto) {
        StockOpname opname = getOpname(id);
        opname.setOpnameDate(dto.getOpnameDate());
        opname.setNotes(dto.getNotes());
        return EntityMapper.toStockOpnameDto(stockOpnameRepository.save(opname));
    }

    public void delete(Long id) {
        stockOpnameRepository.delete(getOpname(id));
    }

    private OpnameStatus resolveStatus(int difference) {
        if (difference == 0) {
            return OpnameStatus.MATCHED;
        }
        return difference < 0 ? OpnameStatus.SHORTAGE : OpnameStatus.OVERAGE;
    }

    private StockOpname getOpname(Long id) {
        return stockOpnameRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Stock opname not found"));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    private Warehouse getWarehouse(Long id) {
        return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
    }
}
