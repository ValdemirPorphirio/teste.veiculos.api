package br.com.tinnova.teste.veiculos.infrastructure.gateways;

import br.com.tinnova.teste.veiculos.domain.model.Veiculo;
import br.com.tinnova.teste.veiculos.domain.repository.VeiculoRepository;
import br.com.tinnova.teste.veiculos.infrastructure.persistences.VeiculoEntity;
import br.com.tinnova.teste.veiculos.infrastructure.persistences.VeiculosRepositoryPersistence;

import java.util.List;
import java.util.stream.Collectors;

public class VeiculosRepositoryH2 implements VeiculoRepository {

    private final VeiculosRepositoryPersistence repository;
    private final VeiculoEntityMapper mapper;

    public VeiculosRepositoryH2(VeiculosRepositoryPersistence repository, VeiculoEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<Veiculo> retornaTodosOsVeiculos() {
        List<VeiculoEntity> listaEntidadesDeVeiculos = repository.findAll();
        return transformarEntidadeEmDominio(listaEntidadesDeVeiculos);
    }

    @Override
    public List<Veiculo> retornaVeiculosConformeParametros(String marca, Integer ano, String cor) {
        List<VeiculoEntity> listaEntidadesDeVeiculos = repository.findByMarcaAndAnoAndCor(marca, ano, cor);
        return transformarEntidadeEmDominio(listaEntidadesDeVeiculos);
    }

    @Override
    public Veiculo adicionaVeiculo(Veiculo veiculo) {
        VeiculoEntity entity = mapper.toEntity(veiculo);
        VeiculoEntity entitySalvo = repository.save(entity);
        return mapper.toDomain(entitySalvo);
    }

    @Override
    public void removeVeiculoCadastrado(Long id) {
        VeiculoEntity veiculoEntity = repository.findById(id).orElseThrow();
        veiculoEntity.setAtivo(false);
        repository.save(veiculoEntity);
    }

    private List<Veiculo> transformarEntidadeEmDominio(List<VeiculoEntity> listaEntidadesDeVeiculos) {
        return listaEntidadesDeVeiculos
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    private List<VeiculoEntity> transformarDominioEmEntidade(List<Veiculo> listaDeVeiculos) {
        return listaDeVeiculos
                .stream()
                .map(mapper::toEntity)
                .collect(Collectors.toList());
    }
}
