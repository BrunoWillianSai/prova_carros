package com.example.prova_carros.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.prova_carros.dtos.CarroResponse;
import com.example.prova_carros.entities.Carro;
import com.example.prova_carros.repositories.CarroRepository;
import com.example.prova_carros.dtos.CarroRequest;
import com.example.prova_carros.mappers.CarroMapper;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CarroService {
    
    @Autowired
    private CarroRepository carroRepository;


    
    public List<CarroResponse> getAllCarro() {
        return carroRepository.findAll()
            .stream()
            .map(CarroMapper::toResponse)
            .toList();
    }
    
    public CarroResponse createCarro(CarroRequest request) {
        Carro carro = CarroMapper.toEntity(request);
        carro = carroRepository.save(carro);
        return CarroMapper.toResponse(carro);
    }
    
    public void deleteCarro(Long id) {
        if (!carroRepository.existsById(id)) {
            throw new EntityNotFoundException("Carro não encontrada");
        }
        carroRepository.deleteById(id);
    }
}
