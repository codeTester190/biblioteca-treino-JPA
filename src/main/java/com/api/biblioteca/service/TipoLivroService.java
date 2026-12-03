package com.api.biblioteca.service;

import com.api.biblioteca.dto.request.TipoLivroRequest;
import com.api.biblioteca.dto.response.TipoLivroResponse;
import com.api.biblioteca.entity.TipoLivro;
import com.api.biblioteca.mapper.TipoLivroMapper;
import com.api.biblioteca.repository.TipoLivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoLivroService {

    private final TipoLivroRepository tipoLivroRepository;
    private final TipoLivroMapper mapper;

    public TipoLivroService(TipoLivroRepository tipoLivroRepository, TipoLivroMapper mapper) {
        this.tipoLivroRepository = tipoLivroRepository;
        this.mapper = mapper;
    }

    public TipoLivroResponse create(TipoLivroRequest request){
        TipoLivro tipoLivro = mapper.toEntity(request);
        TipoLivro resposta = tipoLivroRepository.save(tipoLivro);
        return mapper.toResponse(resposta);
    }

    public List<TipoLivroResponse> findAll(){
        return mapper.toResponseList(tipoLivroRepository.findAll());
    }

    public TipoLivroResponse findById(Integer id){
        return mapper.toResponse(tipoLivroRepository.findById(id).orElseThrow(() -> new RuntimeException("Não foi encontrado com id fornecido")));
    }

    public TipoLivroResponse update(Integer id, TipoLivroRequest request) {

        TipoLivro tipoLivro = tipoLivroRepository.findById(id).orElseThrow(() -> new RuntimeException(""));

        tipoLivro.setNome(request.nome());
        tipoLivro.setDataRegistro(request.dataRegistro());

        return mapper.toResponse(tipoLivroRepository.save(tipoLivro));

    }

    public void delete(Integer id){
        tipoLivroRepository.deleteById(id);
    }
}
