package br.com.tinnova.teste.veiculos.domain.model;

public enum TipoMoedaEnum {
    DOLAR("$"),
    REAL("R$");

    private String simbolo;

   TipoMoedaEnum(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }
}

/*
import java.util.Currency;
import java.util.Locale;

// Obter a moeda USD
Currency usd = Currency.getInstance("USD");
String simbolo = usd.getSymbol(Locale.US); // Retorna "$"

// Obter a moeda BRL
Currency brl = Currency.getInstance("BRL");
String simboloBr = brl.getSymbol(new Locale("pt", "BR")); // Retorna "R$"
*/
