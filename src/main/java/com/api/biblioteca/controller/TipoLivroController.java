package com.api.biblioteca.controller;

import com.api.biblioteca.dto.request.TipoLivroRequest;
import com.api.biblioteca.dto.response.TipoLivroResponse;
import com.api.biblioteca.service.TipoLivroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/api/tipo-livro")
public class TipoLivroController {

    private final TipoLivroService service;

    public TipoLivroController(TipoLivroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TipoLivroResponse> criar(@Valid @RequestBody TipoLivroRequest request) {
        TipoLivroResponse tipoLivro = service.create(request);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(tipoLivro.id()).toUri();

        return ResponseEntity.created(uri).body(tipoLivro);
    }

    @GetMapping
    public ResponseEntity<List<TipoLivroResponse>> listarTodos(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoLivroResponse> buscarPorId(@PathVariable Integer id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoLivroResponse> atualizar(@PathVariable Integer id, @Valid @RequestBody TipoLivroRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }
}
