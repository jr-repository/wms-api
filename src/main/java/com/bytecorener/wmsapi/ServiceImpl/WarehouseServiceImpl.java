package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.WarehouseDto;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {
    private final WarehouseRepository warehouseRepository;

    public List<WarehouseDto> findAll() {
        return warehouseRepository.findAll().stream().map(EntityMapper::toWarehouseDto).toList();
    }

    public WarehouseDto findById(Long id) {
        return EntityMapper.toWarehouseDto(getWarehouse(id));
    }

    public WarehouseDto create(WarehouseDto dto) {
        Warehouse warehouse = new Warehouse();
        apply(warehouse, dto);
        return EntityMapper.toWarehouseDto(warehouseRepository.save(warehouse));
    }

    public WarehouseDto update(Long id, WarehouseDto dto) {
        Warehouse warehouse = getWarehouse(id);
        apply(warehouse, dto);
        return EntityMapper.toWarehouseDto(warehouseRepository.save(warehouse));
    }

    public void delete(Long id) {
        warehouseRepository.delete(getWarehouse(id));
    }

    private void apply(Warehouse warehouse, WarehouseDto dto) {
        warehouse.setCode(dto.getCode());
        warehouse.setName(dto.getName());
        warehouse.setAddress(dto.getAddress());
        warehouse.setManagerName(dto.getManagerName());
        warehouse.setActive(dto.getActive() == null || dto.getActive());
    }

    private Warehouse getWarehouse(Long id) {
        return warehouseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
    }
}
