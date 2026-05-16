package com.bytecorener.wmsapi.Service;

import java.util.List;

public interface CrudService<T> {
    List<T> findAll();
    T findById(Long id);
    T create(T dto);
    T update(Long id, T dto);
    void delete(Long id);
}
