package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.ProductDto;
import com.bytecorener.wmsapi.Entity.Category;
import com.bytecorener.wmsapi.Entity.Product;
import com.bytecorener.wmsapi.Entity.Warehouse;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.CategoryRepository;
import com.bytecorener.wmsapi.Repository.ProductRepository;
import com.bytecorener.wmsapi.Repository.WarehouseRepository;
import com.bytecorener.wmsapi.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final WarehouseRepository warehouseRepository;

    public List<ProductDto> findAll() {
        return productRepository.findAll().stream().map(EntityMapper::toProductDto).toList();
    }

    public ProductDto findById(Long id) {
        return EntityMapper.toProductDto(getProduct(id));
    }

    public ProductDto create(ProductDto dto) {
        Product product = new Product();
        apply(product, dto);
        return EntityMapper.toProductDto(productRepository.save(product));
    }

    public ProductDto update(Long id, ProductDto dto) {
        Product product = getProduct(id);
        apply(product, dto);
        return EntityMapper.toProductDto(productRepository.save(product));
    }

    public void delete(Long id) {
        productRepository.delete(getProduct(id));
    }

    public List<ProductDto> findLowStock() {
        return productRepository.findLowStockProducts().stream().map(EntityMapper::toProductDto).toList();
    }

    private void apply(Product product, ProductDto dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        Warehouse warehouse = warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
        product.setSku(dto.getSku());
        product.setName(dto.getName());
        product.setCategory(category);
        product.setWarehouse(warehouse);
        product.setQuantity(dto.getQuantity() == null ? 0 : dto.getQuantity());
        product.setMinimumStock(dto.getMinimumStock() == null ? 0 : dto.getMinimumStock());
        product.setPrice(dto.getPrice());
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }
}
