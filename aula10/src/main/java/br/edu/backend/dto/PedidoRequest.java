package br.edu.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record PedidoRequest(
        @NotNull(message = "clienteId é obrigatório") Long clienteId,
        @NotNull(message = "valorTotal é obrigatório")
        @Positive(message = "valorTotal deve ser positivo") BigDecimal valorTotal) {
}
