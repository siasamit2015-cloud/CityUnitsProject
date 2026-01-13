package com.example.alpha.repository;

import com.example.alpha.model.Unit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnitRepository extends JpaRepository<Unit, Long> {
    List<Unit> findDistinctByCategories_NameIgnoreCase(String categoryName);
}

