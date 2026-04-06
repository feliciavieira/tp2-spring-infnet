package com.infnet.tp2_spring.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "missoes", schema = "aventura")
public class Missao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String descricao;
    private String status; //CONCLUIDA
}