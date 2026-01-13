package com.example.alpha.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Unit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private int visitors;

    @ManyToMany
    @JoinTable(
            name = "unit_category",
            joinColumns = @JoinColumn(name = "unit_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories;

    // Default constructor for JPA
    @SuppressWarnings("unused")
    public Unit() {}

    // Constructor med alla fält (utom id)
    public Unit(String name, String address, int visitors, Set<Category> categories) {
        this.name = name;
        this.address = address;
        this.visitors = visitors;
        this.categories = categories;
    }

    // ---------------- Getters och Setters ----------------

    @SuppressWarnings("unused")
    public Long getId() {
        return id;
    }

    @SuppressWarnings("unused")
    public void setId(Long id) {
        this.id = id;
    }

    @SuppressWarnings("unused")
    public String getName() {
        return name;
    }

    @SuppressWarnings("unused")
    public void setName(String name) {
        this.name = name;
    }

    @SuppressWarnings("unused")
    public String getAddress() {
        return address;
    }

    @SuppressWarnings("unused")
    public void setAddress(String address) {
        this.address = address;
    }

    @SuppressWarnings("unused")
    public int getVisitors() {
        return visitors;
    }

    @SuppressWarnings("unused")
    public void setVisitors(int visitors) {
        this.visitors = visitors;
    }

    @SuppressWarnings("unused")
    public Set<Category> getCategories() {
        return categories;
    }

    @SuppressWarnings("unused")
    public void setCategories(Set<Category> categories) {
        this.categories = categories;
    }
}
