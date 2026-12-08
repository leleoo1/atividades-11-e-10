package br.edu.backend.service;

import br.edu.backend.dto.PedidoRequest;
import br.edu.backend.dto.PedidoResponse;
import br.edu.backend.exception.ClienteNaoEncontradoException;
import br.edu.backend.model.Cliente;
import br.edu.backend.model.Pedido;
import br.edu.backend.repository.ClienteRepository;
import br.edu.backend.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private PedidoService service;

    // ---- Cliente existente ----
    @Test
    void deveCadastrarPedidoQuandoClienteExistir() {
        // Arrange
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNome("Maria");

        Pedido salvo = new Pedido();
        salvo.setId(10L);
        salvo.setCliente(cliente);
        salvo.setValorTotal(new BigDecimal("200"));

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(pedidoRepository.save(any(Pedido.class))).thenReturn(salvo);

        PedidoRequest request = new PedidoRequest(1L, new BigDecimal("200"));

        // Act
        PedidoResponse resultado = service.cadastrar(request);

        // Assert
        assertEquals(10L, resultado.id());
        assertEquals(1L, resultado.clienteId());
        assertEquals(new BigDecimal("200"), resultado.valorTotal());
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }

    // ---- Cliente inexistente: Optional.empty() ----
    @Test
    void deveLancarErroQuandoClienteNaoExistir() {
        // Arrange
        when(clienteRepository.findById(999L)).thenReturn(Optional.empty());
        PedidoRequest request = new PedidoRequest(999L, new BigDecimal("200"));

        // Act + Assert
        assertThrows(ClienteNaoEncontradoException.class, () -> service.cadastrar(request));
    }

    // ---- Não deve salvar ----
    @Test
    void naoDeveSalvarPedidoQuandoClienteNaoExistir() {
        when(clienteRepository.findById(999L)).thenReturn(Optional.empty());
        PedidoRequest request = new PedidoRequest(999L, new BigDecimal("200"));

        assertThrows(ClienteNaoEncontradoException.class, () -> service.cadastrar(request));

        verify(pedidoRepository, never()).save(any());
    }
}
