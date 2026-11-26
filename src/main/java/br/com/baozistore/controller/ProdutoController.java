package br.com.baozistore.controller;

import java.math.BigDecimal;
import java.util.List;
import br.com.baozistore.model.Produto;
import br.com.baozistore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Entrada entrada) {
        Produto salvo = repository.save(new Produto(entrada.nome(), entrada.preco(), entrada.estoque()));
        var localizacao = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(localizacao).body(salvo);
    }

    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Produto consultar(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        Produto registro = consultar(id);
        try {
            repository.delete(registro);
        } catch (DataIntegrityViolationException erro) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "O registro está vinculado a um pedido", erro);
        }
    }

    public record Entrada(
        @NotBlank @Size(max = 120) String nome,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal preco,
        @NotNull Boolean estoque
    ) {}
}
