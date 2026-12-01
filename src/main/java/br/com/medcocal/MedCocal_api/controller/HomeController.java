package br.com.medcocal.medcocal_api.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @GetMapping("/")
    public ResponseEntity> status() {
        return ResponseEntity.ok(Map.of(
            "status", "online",
            "api", "MedCocal API",
            "endpoints", "/api/pacientes, /api/medicos, /api/servicos, /api/agendamentos"
        ));
    }
}