
package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "category_sequences")
public class CategorySequence {

    @Id
    private String category;

    @Column(nullable = false)
    private Long nextNumber;

    public CategorySequence() {
    }

    public CategorySequence(String category, Long nextNumber) {
        this.category = category;
        this.nextNumber = nextNumber;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Long getNextNumber() {
        return nextNumber;
    }

    public void setNextNumber(Long nextNumber) {
        this.nextNumber = nextNumber;
    }
}
