package com.valle.reportes.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class IncendioController {

    @GetMapping
    public String mensaje() {
        return "¡Hola! El sistema de incendios de Valle del Sol está funcionando.";
    }
}
