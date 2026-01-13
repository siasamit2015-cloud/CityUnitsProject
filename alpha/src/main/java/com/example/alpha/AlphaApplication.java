package com.example.alpha;

import com.example.alpha.model.Unit;
import com.example.alpha.service.UnitService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Set;

@SpringBootApplication
public class AlphaApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlphaApplication.class, args);
    }

    @Bean
    @SuppressWarnings("unused") // IntelliJ flaggar ibland runner som never used
    CommandLineRunner runner(UnitService unitService) {
        return args -> {

            // Skapa exempel-enheter och spara returvärden för att slippa "Return value is never used"
            Unit valhalla = unitService.createUnit(
                    "Valhallabadet",
                    "Badgatan 3",
                    201,
                    Set.of("Simhall", "Simskola")
            );

            Unit rosen = unitService.createUnit(
                    "Rosens fritidsgård",
                    "Fritidsgårdsgatan 1",
                    0,
                    Set.of("Fritidsgård")
            );

            // Du kan logga om du vill se att enheterna skapats
            System.out.println("Skapade enheter: " + valhalla.getName() + ", " + rosen.getName());
        };
    }
}
