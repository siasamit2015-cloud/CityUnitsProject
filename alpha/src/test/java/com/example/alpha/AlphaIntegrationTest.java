package com.example.alpha;

import com.example.alpha.model.Category;
import com.example.alpha.model.Unit;
import com.example.alpha.repository.CategoryRepository;
import com.example.alpha.repository.UnitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AlphaIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private UnitRepository unitRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @BeforeEach
    void setup() {
        categoryRepository.deleteAll();
        unitRepository.deleteAll();

        Category simhall = new Category("Simhall");
        Category simskola = new Category("Simskola");
        categoryRepository.saveAll(Set.of(simhall, simskola));

        Unit valhallabadet = new Unit("Valhallabadet", "Badgatan 3", 201, Set.of(simhall, simskola));
        unitRepository.save(valhallabadet);
    }

    @Test
    void testGetAllUnits() {
        Unit[] units = restTemplate.getForObject("/alpha/api/units", Unit[].class);
        assertThat(units).hasSize(1);
        assertThat(units[0].getName()).isEqualTo("Valhallabadet");
    }
}
