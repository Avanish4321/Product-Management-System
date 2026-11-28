
package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping({"/api/products", "/api/v1/products"})
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Create product
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody Product product) {
        return service.create(product);
    }

    // Get all products
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // Update product
    @PutMapping("/{id}")
    public Product update(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {
        return service.update(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // Existing category endpoint (preserved for frontend)
    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return service.byCategory(category);
    }

    // Required category report
    @GetMapping("/reports/category")
    public List<Product> categoryReport(
            @RequestParam String category) {
        return service.byCategory(category);
    }

    // Required minimum price report
    @GetMapping("/reports/price")
    public List<Product> priceReport(
            @RequestParam BigDecimal minPrice) {
        return service.byMinimumPrice(minPrice);
    }

    // Old minimum price endpoint (preserved)
    @GetMapping("/reports/min-price")
    public List<Product> byMinimumPrice(
            @RequestParam BigDecimal value) {
        return service.byMinimumPrice(value);
    }

    // Top stock report
    @GetMapping("/reports/top-stock")
    public List<Product> topStock(
            @RequestParam(defaultValue = "5") int limit) {
        return service.topStock(limit);
    }

    // Low stock report
    @GetMapping("/reports/low-stock")
    public List<Product> lowStock(
            @RequestParam(defaultValue = "5") int threshold) {
        return service.lowStock(threshold);
    }

    // Preview next category-specific Product ID
    @GetMapping("/preview-id")
    public String previewNextCategoryId(
            @RequestParam String category) {
        return service.previewNextCategoryId(category);
    }
}
