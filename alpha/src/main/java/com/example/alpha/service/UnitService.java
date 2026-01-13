package com.example.alpha.service;

import com.example.alpha.model.Unit;
import com.example.alpha.model.Category;
import com.example.alpha.repository.UnitRepository;
import com.example.alpha.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UnitService {

    private final UnitRepository unitRepository;
    private final CategoryRepository categoryRepository;

    public UnitService(UnitRepository unitRepository, CategoryRepository categoryRepository) {
        this.unitRepository = unitRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Unit> getAllUnits() {
        return unitRepository.findAll();
    }

    public Optional<Unit> getUnitById(Long id) {
        return unitRepository.findById(id);
    }

    public List<Unit> getUnitsByCategory(String categoryName) {
        return unitRepository.findDistinctByCategories_NameIgnoreCase(categoryName);
    }

    public Unit updateVisitors(Long id, int visitorsToAdd) {
        Unit unit = unitRepository.findById(id).orElseThrow();
        unit.setVisitors(unit.getVisitors() + visitorsToAdd);
        return unitRepository.save(unit);
    }

    // Ny metod för att skapa en enhet med kategorier
    public Unit createUnit(String name, String address, int visitors, Set<String> categoryNames) {
        Set<Category> categories = new HashSet<>();

        for (String catName : categoryNames) {
            // Använd findByNameIgnoreCase, skapa kategori om den inte finns
            Category category = categoryRepository.findByNameIgnoreCase(catName)
                    .orElseGet(() -> categoryRepository.save(new Category(catName)));
            categories.add(category);
        }

        Unit unit = new Unit(name, address, visitors, categories);
        return unitRepository.save(unit);
    }
}
