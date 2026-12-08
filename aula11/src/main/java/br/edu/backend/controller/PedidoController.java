package br.edu.backend.controller;

import br.edu.backend.dto.PedidoRequest;
import br.edu.backend.dto.PedidoResponse;
import br.edu.backend.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse cadastrar(@Valid @RequestBody PedidoRequest request) {
        return service.cadastrar(request);
    }
}
