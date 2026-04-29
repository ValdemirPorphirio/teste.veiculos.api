package br.com.tinnova.teste.veiculos.domain.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import jakarta.persistence.Transient;

import java.math.BigDecimal;


@Embeddable
public class Preco {


    @Column(name = "preco", nullable = false, precision = 19, scale = 2)
    private BigDecimal valor;

    @Transient
    private TipoMoedaEnum tipoMoeda;

    public Preco(BigDecimal valor, TipoMoedaEnum moeda) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Valor não pode ser menor ou igual a zero");
        this.valor = valor;
        this.tipoMoeda = moeda;
    }
}