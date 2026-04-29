package br.com.tinnova.teste.veiculos.api.controller;

import br.com.tinnova.teste.veiculos.domain.model.Preco;
import br.com.tinnova.teste.veiculos.domain.model.Veiculo;

public class VeiculoDtoMapper {

    VeiculoDto toDto(Veiculo domain) {
        Preco preco = new Preco(domain.getPreco().getValor(), domain.getPreco().getTipoMoeda());
        return new VeiculoDto(domain.getId(),domain.getPlaca(), domain.getMarca(), domain.getCor(), domain.getAno(), preco, domain.getAtivo());
    }

    Veiculo toDomain(VeiculoDto dto) {
        Preco preco = new Preco(dto.getPreco().getValor(), dto.getPreco().getTipoMoeda());
        return new Veiculo(dto.getId(), dto.getPlaca(), dto.getMarca(), dto.getCor(), dto.getAno(), preco, dto.getAtivo());
    }
}