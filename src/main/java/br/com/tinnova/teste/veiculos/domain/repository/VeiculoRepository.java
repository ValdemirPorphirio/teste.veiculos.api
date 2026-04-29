package br.com.tinnova.teste.veiculos.domain.repository;

import br.com.tinnova.teste.veiculos.domain.model.Veiculo;

import java.util.List;

public interface VeiculoRepository {

    List<Veiculo> retornaTodosOsVeiculos();
    List<Veiculo> retornaVeiculosConformeParametros(String marca, Integer ano, String cor);
    Veiculo adicionaVeiculo(Veiculo veiculo);
    void removeVeiculoCadastrado(Long id);
}