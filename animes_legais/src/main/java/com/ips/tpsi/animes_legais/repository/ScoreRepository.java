package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Integer> {
}
