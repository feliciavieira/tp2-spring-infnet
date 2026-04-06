package com.infnet.tp2_spring.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "companheiros", schema = "aventura")
public class Companheiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String tipo; // Ex: Lobo, Fada

    @ManyToOne
    @JoinColumn(name = "aventureiro_id", nullable = false)
    private Aventureiro aventureiro;
}