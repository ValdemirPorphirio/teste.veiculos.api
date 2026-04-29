package br.com.tinnova.teste.veiculos.infrastructure.gateways;

import br.com.tinnova.teste.veiculos.domain.model.Veiculo;
import br.com.tinnova.teste.veiculos.infrastructure.persistences.VeiculoEntity;

public class VeiculoEntityMapper {
    public Veiculo toDomain(VeiculoEntity entity) {
        return new Veiculo(entity.getPlaca(), entity.getMarca(), entity.getCor(), entity.getAno(), entity.getPreco());
    }


}
