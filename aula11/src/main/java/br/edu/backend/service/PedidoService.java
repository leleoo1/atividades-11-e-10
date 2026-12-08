package br.edu.backend.service;

import br.edu.backend.dto.PedidoRequest;
import br.edu.backend.dto.PedidoResponse;
import br.edu.backend.exception.ClienteNaoEncontradoException;
import br.edu.backend.model.Cliente;
import br.edu.backend.model.Pedido;
import br.edu.backend.repository.ClienteRepository;
import br.edu.backend.repository.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    public PedidoResponse cadastrar(PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new ClienteNaoEncontradoException(request.clienteId()));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setValorTotal(request.valorTotal());

        Pedido salvo = pedidoRepository.save(pedido);
        log.info("Pedido {} criado", salvo.getId());

        return new PedidoResponse(salvo.getId(), cliente.getId(), salvo.getValorTotal());
    }
}
