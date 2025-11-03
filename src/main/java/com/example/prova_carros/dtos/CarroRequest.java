package com.example.prova_carros.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;




public record CarroRequest(


    @NotBlank(message = "O modelo é obrigatório")
    @Size(min = 2, max = 100, message = "O modelo deve ter entre 2 e 100 caracteres")
    String modelo,

    @NotBlank(message = "A placa é obrigatória")
    @Size(min = 7, max = 7, message = "A placa deve ter 7 caracteres")
    String placa,

    @NotNull(message = "O ano é obrigatório")
    @Min(value = 1886, message = "Ano inválido") 
    Integer ano,

    @NotNull(message = "O campo disponibilidade é obrigatório")
    Boolean disponibilidade, 

    @NotBlank(message = "A cor é obrigatória")
    String cor,

    @NotBlank(message = "A descrição é obrigatória")
    @Size(min = 2, max = 300, message = "A descrição deve ter entre 2 e 300 caracteres")
    String descricao

    

){}