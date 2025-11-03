package com.example.prova_carros.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.prova_carros.entities.Carro;


@Repository
public interface CarroRepository extends JpaRepository<Carro, Long> {
}