package com.infnet.tp2_spring.repository;

import com.infnet.tp2_spring.model.Aventureiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AventureiroRepository extends JpaRepository<Aventureiro, Long> {

    // 1. Relatório
    @Query("SELECT a.organizacao.nome, COUNT(a) FROM Aventureiro a GROUP BY a.organizacao.nome")
    List<Object[]> relatorioPorOrganizacao();

    // 2. Ranking:
    @Query("SELECT a.nome, COUNT(c) FROM Aventureiro a JOIN a.companheiros c GROUP BY a.nome ORDER BY COUNT(c) DESC")
    List<Object[]> rankingPorCompanheiros();
}