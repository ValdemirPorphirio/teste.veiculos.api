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

    @Embedded
    private Preco preco;

    public VeiculoEntity() {
    }

    public VeiculoEntity(String marca, String cor, Integer ano, Preco preco, String placa) {
        this.marca = marca;
        this.cor = cor;
        this.ano = ano;
        this.preco = preco;
        this.placa = placa;
    }
}