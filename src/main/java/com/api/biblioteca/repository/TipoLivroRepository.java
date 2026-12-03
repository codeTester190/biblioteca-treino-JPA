package com.api.biblioteca.repository;

import com.api.biblioteca.entity.TipoLivro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoLivroRepository extends JpaRepository<TipoLivro, Integer> {
}
