package br.edu.backend.dto;

import java.math.BigDecimal;

public record PedidoResponse(Long id, Long clienteId, BigDecimal valorTotal) {
}
