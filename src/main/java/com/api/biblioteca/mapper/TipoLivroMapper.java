package com.api.biblioteca.mapper;

import com.api.biblioteca.dto.request.TipoLivroRequest;
import com.api.biblioteca.dto.response.TipoLivroResponse;
import com.api.biblioteca.entity.TipoLivro;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TipoLivroMapper {

    public TipoLivro toEntity(TipoLivroRequest request){
        return TipoLivro.builder()
                .nome(request.nome())
                .dataRegistro(request.dataRegistro())
                .build();
    }

    public TipoLivroResponse toResponse(TipoLivro livro){
        return new TipoLivroResponse(
                livro.getId(),
                livro.getNome(),
                livro.getDataRegistro()
        );
    }

    public List<TipoLivroResponse> toResponseList(List<TipoLivro> livros){
        return livros.stream().map(this::toResponse).toList();
    }
}
