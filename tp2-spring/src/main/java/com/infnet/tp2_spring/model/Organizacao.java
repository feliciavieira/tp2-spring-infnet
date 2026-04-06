package com.infnet.tp2_spring.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Entity
@Data // Isso aqui é o Lombok (gera os Getters/Setters sozinho)
@Table(name = "organizacoes", schema = "audit")
public class Organizacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Boolean ativo;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;
}