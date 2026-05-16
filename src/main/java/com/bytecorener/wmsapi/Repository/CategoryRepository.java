package com.bytecorener.wmsapi.Repository;

import com.bytecorener.wmsapi.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
