package br.edu.backend.controller;

import br.edu.backend.dto.ClienteRequest;
import br.edu.backend.model.Cliente;
import br.edu.backend.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** Controller mínimo, só para criar clientes e testar a API conectada ao banco. */
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente cadastrar(@Valid @RequestBody ClienteRequest request) {
        Cliente c = new Cliente();
        c.setNome(request.nome());
        return repository.save(c);
    }
}
