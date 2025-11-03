package com.example.prova_carros.mappers;

import com.example.prova_carros.dtos.CarroRequest;
import com.example.prova_carros.dtos.CarroResponse;
import com.example.prova_carros.entities.Carro;

public class CarroMapper {
    
    // converte CarroRequest (dados vindos do cliente) para Carro (entidade do banco)
    // usada normalmente nos métodos POST e PUT
    public static Carro toEntity(CarroRequest request) {
        Carro carro = new Carro();
        carro.setModelo(request.modelo());
        carro.setPlaca(request.placa());
        carro.setAno(request.ano());
        carro.setDisponibilidade(request.disponibilidade());
        carro.setCor(request.cor());
        carro.setDescricao(request.descricao());
        return carro;
    }

    // converte Carro (entidade do banco) para CarroResponse (dados enviados ao cliente)
    // usada normalmente nos métodos GET e no retorno do POST e PUT
    public static CarroResponse toResponse(Carro carro) {
        return new CarroResponse(
            carro.getId(),
            carro.getModelo(),
            carro.getPlaca(),
            carro.getAno(),
            carro.getDisponibilidade(),
            carro.getCor(),
            carro.getDescricao()
        );
    }
}
