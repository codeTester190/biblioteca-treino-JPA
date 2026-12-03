package com.api.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "livro")
@Builder
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50, nullable = false)
    private String titulo;

    @Column(length = 50, nullable = false)
    private String autor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "assunto_id")
    private TipoLivro tipoLivro;

    @Column(name = "lancamento", nullable = false)
    private LocalDate dataLancamento;

    @Column(nullable = false)
    private Integer copias;

    @Column(length = 10, nullable = false, unique = true)
    private String ISBN;

    @Column(name = "valor_pago", precision = 6, scale = 2)
    private BigDecimal valorPago;
}