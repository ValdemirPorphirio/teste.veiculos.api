package br.com.tinnova.teste.veiculos.api.controller;

import br.com.tinnova.teste.veiculos.domain.model.Veiculo;
import br.com.tinnova.teste.veiculos.domain.repository.VeiculoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/veiculos")
public class VeiculosController {

    private final VeiculoRepository repository;
    private final VeiculoDtoMapper mapper;

    public VeiculosController(VeiculoRepository repository, VeiculoDtoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @GetMapping
    public List<VeiculoDto> retornaTodosOsVeiculos() {
        List<Veiculo> listaDeVeiculos = repository.retornaTodosOsVeiculos();
        return listaDeVeiculos
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping(params = {"marca", "ano", "cor"})
    public List<Veiculo> retornaVeiculosConformeParametros(@RequestParam("marca") String marca, @RequestParam("ano") Integer ano, @RequestParam("cor") String cor) {
        return null;
    }

    @GetMapping(params = {"minPreco", "maxPreco"})
    public List<Veiculo> retornaVeiculosRangePreco(@RequestParam("minPreco") Integer valorMinimo, @RequestParam("maxPreco") Integer valorMaximo) {
        return null;
    }

    @GetMapping("/{id}")
    public List<Veiculo> retornaDetalhesDoVeiculo(@PathVariable("id") Long id) {
        return null;
    }


    //Retorna relatório de quantidade de veículos agrupados por marca
    @GetMapping("relatorios/por-marca")
    public List<String> retornaRelatorioPorMarca() {
        return null;
    }

    //Somente Admin
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoDto adicionaVeiculo(@RequestBody VeiculoDto dto) {
        Veiculo veiculoDomain = mapper.toDomain(dto);
        veiculoDomain.setAtivo(true);
        Veiculo veiculoAdicionado = repository.adicionaVeiculo(veiculoDomain);
        return mapper.toDto(veiculoAdicionado);
    }

    @PutMapping
    public String atualizaCadastroVeiculo(@PathVariable("id") Long id) {
        return null;
    }

    @PatchMapping
    public String atualizaParcialCadastroVeiculo(@PathVariable("id") Long id) {
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeVeiculoCadastrado(@PathVariable("id") Long id) {
        repository.removeVeiculoCadastrado(id);
        return ResponseEntity.noContent().build();
    }
}