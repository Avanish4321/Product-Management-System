
package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.entity.CategorySequence;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.CategorySequenceRepository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategorySequenceRepository sequenceRepository;

    private static final Map<String, String> PREFIXES = Map.ofEntries(
        Map.entry("Electronics", "ELE"),
        Map.entry("Computers & Laptops", "COM"),
        Map.entry("Mobile Phones", "MOB"),
        Map.entry("Accessories", "ACC"),
        Map.entry("Furniture", "FUR"),
        Map.entry("Home Appliances", "HAP"),
        Map.entry("Clothing", "CLO"),
        Map.entry("Footwear", "FOO"),
        Map.entry("Sports & Fitness", "SPO"),
        Map.entry("Books & Stationery", "BOO"),
        Map.entry("Beauty & Personal Care", "BEA"),
        Map.entry("Grocery", "GRO"),
        Map.entry("Dairy", "DAI"),
        Map.entry("Kitchen & Dining", "KIT"),
        Map.entry("Automotive", "AUT")
    );

    public ProductServiceImpl(
            ProductRepository repository,
            CategorySequenceRepository sequenceRepository) {
        this.repository = repository;
        this.sequenceRepository = sequenceRepository;
    }

    private String getPrefix(String category) {
        String prefix = PREFIXES.get(category);

        if (prefix != null) {
            return prefix;
        }

        String cleaned = category.replaceAll("[^a-zA-Z]", "").toUpperCase();

        if (cleaned.length() >= 3) {
            return cleaned.substring(0, 3);
        }

        return cleaned;
    }

    private synchronized String generateCategoryId(String category) {
        CategorySequence sequence = sequenceRepository.findById(category)
                .orElse(new CategorySequence(category, 1L));

        long number = sequence.getNextNumber();

        sequence.setNextNumber(number + 1);

        sequenceRepository.save(sequence);

        return getPrefix(category) + "-" + String.format("%03d", number);
    }

    // Assign IDs to existing products that do not have one
    @PostConstruct
    public void initializeExistingProducts() {
        List<Product> products = repository.findAll();

        products.sort(Comparator.comparing(Product::getId));

        for (Product product : products) {
            if (product.getCategoryProductId() == null) {
                product.setCategoryProductId(
                    generateCategoryId(product.getCategory())
                );

                repository.save(product);
            }
        }
    }

    // Preview the next ID without consuming it
    @Override
    public String previewNextCategoryId(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category is required");
        }

        CategorySequence sequence = sequenceRepository.findById(category)
                .orElse(new CategorySequence(category, 1L));

        return getPrefix(category) + "-" +
                String.format("%03d", sequence.getNextNumber());
    }

    @Override
    public synchronized Product create(Product product) {
        product.setCategoryProductId(
            generateCategoryId(product.getCategory())
        );

        return repository.save(product);
    }

    @Override
    public List<Product> getAll() {
        return repository.findAll();
    }

    @Override
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Product not found with id: " + id
                    )
                );
    }

    @Override
    public Product update(Long id, Product input) {
        Product product = getById(id);

        product.setName(input.getName());
        product.setDescription(input.getDescription());
        product.setPrice(input.getPrice());
        product.setQuantity(input.getQuantity());
        product.setCategory(input.getCategory());

        // Keep the original categoryProductId unchanged
        return repository.save(product);
    }

    @Override
    public void delete(Long id) {
        repository.delete(getById(id));
    }

    @Override
    public List<Product> byCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<Product> byMinimumPrice(BigDecimal price) {
        return repository.findByPriceGreaterThanEqual(price);
    }

    // Top stock report using database pagination
  @Override
public List<Product> topStock(int limit) {
    if (limit <= 0) {
        throw new IllegalArgumentException(
            "Limit must be greater than zero"
        );
    }

    return repository.findAllByOrderByQuantityDesc(
        PageRequest.of(0, limit)
    );
}

    @Override
    public List<Product> lowStock(int threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException(
                "Threshold cannot be negative"
            );
        }

        return repository.findByQuantityLessThanEqualOrderByQuantityAsc(
            threshold
        );
    }
}
