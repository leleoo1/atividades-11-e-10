package br.edu.backend.controller;

import br.edu.backend.dto.PedidoResponse;
import br.edu.backend.exception.ClienteNaoEncontradoException;
import br.edu.backend.service.PedidoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PedidoController.class)
class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PedidoService pedidoService;

    @Test
    void deveCriarPedidoValido() throws Exception {
        when(pedidoService.cadastrar(any()))
                .thenReturn(new PedidoResponse(10L, 1L, new BigDecimal("200")));

        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "clienteId": 1, "valorTotal": 200 }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.clienteId").value(1))
                .andExpect(jsonPath("$.valorTotal").value(200));
    }

    // ---- Validation: { "clienteId": null, "valorTotal": -10 } -> 400 ----
    @Test
    void deveRetornar400QuandoEntradaForInvalida() throws Exception {
        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "clienteId": null, "valorTotal": -10 }
                                """))
                .andExpect(status().isBadRequest());

        verify(pedidoService, never()).cadastrar(any());
    }

    @Test
    void deveRetornar404QuandoClienteNaoExistir() throws Exception {
        when(pedidoService.cadastrar(any()))
                .thenThrow(new ClienteNaoEncontradoException(999L));

        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "clienteId": 999, "valorTotal": 200 }
                                """))
                .andExpect(status().isNotFound());
    }
}
