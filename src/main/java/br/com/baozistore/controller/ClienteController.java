package br.com.baozistore.controller;

import java.time.LocalDate;
import java.util.List;
import br.com.baozistore.model.Cliente;
import br.com.baozistore.repository.ClienteRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Cliente> criar(@Valid @RequestBody Entrada entrada) {
        Cliente salvo = repository.save(new Cliente(entrada.nome(), entrada.clienteDesde()));
        var localizacao = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(localizacao).body(salvo);
    }

    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente consultar(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        Cliente registro = consultar(id);
        try {
            repository.delete(registro);
        } catch (DataIntegrityViolationException erro) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "O registro está vinculado a um pedido", erro);
        }
    }

    public record Entrada(
        @NotBlank @Size(max = 120) String nome,
        @NotNull LocalDate clienteDesde
    ) {}
}
