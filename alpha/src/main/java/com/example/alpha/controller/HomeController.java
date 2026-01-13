package com.example.alpha.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/alpha")
    public String home() {
        return "Välkommen till AlphaApplication!";
    }
}
