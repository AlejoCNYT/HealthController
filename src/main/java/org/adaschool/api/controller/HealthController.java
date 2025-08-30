package org.adaschool.api.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        // OJO: el test suele verificar este texto exacto
        return "API working OK!";
    }
}
