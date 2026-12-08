package br.edu.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequest(@NotBlank(message = "nome é obrigatório") String nome) {
}
