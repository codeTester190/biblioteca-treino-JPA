package com.api.biblioteca.dto.response;

import java.time.LocalDate;

public record TipoLivroResponse(
        Integer id,
        String nome,
        LocalDate dataRegistor
) {}
