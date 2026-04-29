package br.com.tinnova.teste.veiculos.api.config;

import br.com.tinnova.teste.veiculos.api.controller.VeiculoDtoMapper;
import br.com.tinnova.teste.veiculos.infrastructure.gateways.VeiculoEntityMapper;
import br.com.tinnova.teste.veiculos.infrastructure.gateways.VeiculosRepositoryH2;
import br.com.tinnova.teste.veiculos.infrastructure.persistences.VeiculosRepositoryPersistence;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VeiculosConfig {

    @Bean
    VeiculoDtoMapper veiculoDtoMapper() {
        return new VeiculoDtoMapper();
    }

    @Bean
    VeiculosRepositoryH2 veiculosRepositoryH2(VeiculosRepositoryPersistence repository, VeiculoEntityMapper mapper) {
        return new VeiculosRepositoryH2(repository, mapper);
    }

    @Bean
    VeiculoEntityMapper veiculoEntityMapper() {
        return new VeiculoEntityMapper();
    }
}