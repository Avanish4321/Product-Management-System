
package com.example.demo.service;

import com.example.demo.entity.Product;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    Product create(Product product);

    List<Product> getAll();

    Product getById(Long id);

    Product update(Long id, Product product);

    void delete(Long id);

    List<Product> byCategory(String category);

    List<Product> byMinimumPrice(BigDecimal minPrice);

    List<Product> topStock(int limit);

    List<Product> lowStock(int threshold);

    String previewNextCategoryId(String category);
}
