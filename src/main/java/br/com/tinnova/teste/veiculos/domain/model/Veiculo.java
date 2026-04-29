package br.com.tinnova.teste.veiculos.domain.model;

public class Veiculo {

    private Long id;
    private String placa;
    private String marca;
    private String cor;
    private Integer ano;
    private Preco preco;
    private Boolean ativo;

    public Veiculo(Long id, String placa, String marca, String cor, Integer ano, Preco preco, Boolean ativo) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.cor = cor;
        this.ano = ano;
        this.preco = preco;
        this.ativo = ativo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Preco getPreco() {
        return preco;
    }

    public void setPreco(Preco preco) {
        this.preco = preco;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}