package br.com.tinnova.teste.veiculos.infrastructure.persistences;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeiculosRepositoryPersistence extends JpaRepository<VeiculoEntity, Long> {
    List<VeiculoEntity> findByMarcaAndAnoAndCor(String marca, Integer ano, String cor);

}
