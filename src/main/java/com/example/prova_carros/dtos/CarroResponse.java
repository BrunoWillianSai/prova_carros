package com.example.prova_carros.dtos;


public record CarroResponse(
    Long id,
    String modelo,
    String placa,
    Integer  ano,
    Boolean disponibilidade,
    String cor,
    String descricao

) {}
