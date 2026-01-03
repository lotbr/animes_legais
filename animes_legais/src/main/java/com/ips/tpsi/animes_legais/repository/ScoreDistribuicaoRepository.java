package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.ScoreDistribuicao;
import com.ips.tpsi.animes_legais.entities.ScoreDistribuicaoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScoreDistribuicaoRepository extends JpaRepository<ScoreDistribuicao, ScoreDistribuicaoId> {
}
