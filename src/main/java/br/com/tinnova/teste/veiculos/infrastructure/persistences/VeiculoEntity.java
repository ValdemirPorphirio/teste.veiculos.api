package br.com.tinnova.teste.veiculos.infrastructure.persistences;

import br.com.tinnova.teste.veiculos.domain.model.Preco;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name= "veiculos")
@Data
public class VeiculoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false, unique = true)
    private String placa;
    private String marca;
    private String cor;
    private Integer ano;

    @Column(name="in_ativo")
    private Boolean ativo;

    @Embedded
    private Preco preco;

    public VeiculoEntity() {
    }

    public VeiculoEntity(Long id, String placa, String marca, String cor, Integer ano, Preco preco, Boolean ativo) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.cor = cor;
        this.ano = ano;
        this.preco = preco;
        this.ativo = ativo;
    }
}