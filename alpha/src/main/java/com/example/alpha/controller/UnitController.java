package com.example.alpha.controller;

import com.example.alpha.model.Unit;
import com.example.alpha.service.UnitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alpha/api/units")
@SuppressWarnings("unused")  // IntelliJ flaggar ibland controllers som never used
public class UnitController {

    private final UnitService unitService;

    public UnitController(UnitService unitService) {
        this.unitService = unitService;
    }

    @GetMapping
    public List<Unit> getAllUnits() {
        return unitService.getAllUnits();
    }

    @GetMapping("/{id}")
    public Unit getUnitById(@PathVariable Long id) {
        return unitService.getUnitById(id).orElse(null);
    }

    @GetMapping("/category/{categoryName}")
    public List<Unit> getUnitsByCategory(@PathVariable String categoryName) {
        return unitService.getUnitsByCategory(categoryName);
    }

    @PostMapping("/{id}/addVisitors")
    public Unit addVisitors(@PathVariable Long id, @RequestParam int visitors) {
        return unitService.updateVisitors(id, visitors);
    }
}

