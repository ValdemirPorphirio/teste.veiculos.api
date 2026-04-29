package br.com.tinnova.teste.veiculos.domain.model;

import lombok.Getter;

@Getter
public enum TipoMoedaEnum {
    DOLAR("$"),
    REAL("R$");

    private final String simbolo;

   TipoMoedaEnum(String simbolo) {
        this.simbolo = simbolo;
    }
}
