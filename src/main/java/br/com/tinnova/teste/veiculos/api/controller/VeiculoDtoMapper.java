package br.com.tinnova.teste.veiculos.api.controller;

import br.com.tinnova.teste.veiculos.domain.model.Veiculo;

public class VeiculoDtoMapper {

    VeiculoDto toDto(Veiculo domain) {
        return new VeiculoDto(domain.getPlaca(), domain.getMarca(), domain.getCor(), domain.getAno(), domain.getPreco());
    }

    Veiculo toDomain(Veiculo dto) {
        return new Veiculo(dto.getPlaca(), dto.getMarca(), dto.getCor(), dto.getAno(), dto.getPreco());
    }
}
