package com.bytecorener.wmsapi.Service;

import com.bytecorener.wmsapi.DTO.ProductDto;

import java.util.List;

public interface ProductService extends CrudService<ProductDto> {
    List<ProductDto> findLowStock();
}
