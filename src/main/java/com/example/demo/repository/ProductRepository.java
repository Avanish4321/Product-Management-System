
package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findByPriceGreaterThanEqual(BigDecimal minPrice);

    // Top stock using pagination
    List<Product> findAllByOrderByQuantityDesc(Pageable pageable);

    // Low stock products
    List<Product> findByQuantityLessThanEqualOrderByQuantityAsc(Integer threshold);
}
