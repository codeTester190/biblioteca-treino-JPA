package com.api.biblioteca.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record TipoLivroRequest(

        @NotBlank(message = "nome é obrigatorio")
        String nome,
        LocalDate dataRegistro
) {}
