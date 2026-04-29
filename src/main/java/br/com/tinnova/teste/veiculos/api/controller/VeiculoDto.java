package br.com.tinnova.teste.veiculos.api.controller;

import br.com.tinnova.teste.veiculos.domain.model.Preco;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VeiculoDto {

    private Long id;
    private String placa;
    private String marca;
    private String cor;
    private Integer ano;
    private Preco preco;
    private Boolean ativo;
}
