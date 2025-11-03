package com.example.prova_carros.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.prova_carros.dtos.CarroRequest;
import com.example.prova_carros.dtos.CarroResponse;
import com.example.prova_carros.services.CarroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/carro")
@CrossOrigin
public class CarroController {
    
    @Autowired
    private CarroService carroService;


    
    @GetMapping
    public ResponseEntity<List<CarroResponse>> getAllCarro() {
        List<CarroResponse> carro = carroService.getAllCarro();
        return ResponseEntity.ok(carro);
    }
    
    
    @PostMapping
    public ResponseEntity<CarroResponse> createCarro(@Valid @RequestBody CarroRequest request) {
        CarroResponse carro = carroService.createCarro(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(carro.id())
            .toUri();
        return ResponseEntity.created(location).body(carro);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarro(@PathVariable Long id) {
        carroService.deleteCarro(id);
        return ResponseEntity.noContent().build();
    }
}