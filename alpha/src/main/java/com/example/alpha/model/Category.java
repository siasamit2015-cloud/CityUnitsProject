package com.example.alpha.model;

import jakarta.persistence.*;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @JsonIgnore
    @ManyToMany(mappedBy = "categories")
    private Set<Unit> units;

    // Default constructor for JPA
    @SuppressWarnings("unused")
    public Category() {}

    // Constructor med namn
    public Category(String name) {
        this.name = name;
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
    public Set<Unit> getUnits() {
        return units;
    }

    @SuppressWarnings("unused")
    public void setUnits(Set<Unit> units) {
        this.units = units;
    }
}
