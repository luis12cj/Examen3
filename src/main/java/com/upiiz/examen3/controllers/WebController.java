package com.upiiz.examen3.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        // Busca index.html en src/main/resources/templates/
        return "index";
    }
}
