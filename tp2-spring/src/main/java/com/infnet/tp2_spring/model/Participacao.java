package com.infnet.tp2_spring.model;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;

@Entity
@Data
@Table(name = "participacoes_missao", schema = "aventura")
public class Participacao {

    @EmbeddedId
    private ParticipacaoId id = new ParticipacaoId();

    @ManyToOne
    @MapsId("aventureiroId")
    private Aventureiro aventureiro;

    @ManyToOne
    @MapsId("missaoId")
    private Missao missao;

    private String funcaoNaMissao; // Ex: Tanque, Curador
}

@Embeddable
@Data
class ParticipacaoId implements Serializable {
    private Long aventureiroId;
    private Long missaoId;
}