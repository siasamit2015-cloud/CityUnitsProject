package com.example.beta.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Random;

@SuppressWarnings("unused") // tar bort “never used” varningar
@Service
public class VisitorUpdateService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();

    @Value("${alpha.api.url}")
    private String alphaApiUrl;

    @Scheduled(cron = "${visitor.update.cron}")
    public void updateVisitors() {

        UnitDTO[] units = restTemplate.getForObject(
                alphaApiUrl + "/alpha/api/units",
                UnitDTO[].class
        );

        if (units == null) return;

        for (UnitDTO unit : units) {
            int visitorsToAdd = random.nextInt(1001);

            restTemplate.put(
                    alphaApiUrl + "/alpha/api/units/" + unit.getId()
                            + "/visitors?visitors=" + visitorsToAdd,
                    null
            );
        }
    }

    // DTO-klass för JSON-mappning
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class UnitDTO {
        private Long id;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
    }
}

