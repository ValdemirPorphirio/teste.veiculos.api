package br.com.tinnova.teste.veiculos.infrastructure.gateways;

import br.com.tinnova.teste.veiculos.domain.model.Preco;
import br.com.tinnova.teste.veiculos.domain.model.TipoMoedaEnum;
import br.com.tinnova.teste.veiculos.domain.model.Veiculo;
import br.com.tinnova.teste.veiculos.infrastructure.persistences.VeiculoEntity;

public class VeiculoEntityMapper {
    public Veiculo toDomain(VeiculoEntity entity) {
        Preco preco = new Preco(entity.getPreco().getValor(), TipoMoedaEnum.DOLAR);
        return new Veiculo(entity.getId(), entity.getPlaca(), entity.getMarca(), entity.getCor(), entity.getAno(), preco, entity.getAtivo());
    }

    public VeiculoEntity toEntity(Veiculo domain) {
        Preco preco = new Preco(domain.getPreco().getValor(), TipoMoedaEnum.DOLAR);
        return new VeiculoEntity(domain.getId(), domain.getPlaca(), domain.getMarca(), domain.getCor(), domain.getAno(), preco, domain.getAtivo());
    }
}