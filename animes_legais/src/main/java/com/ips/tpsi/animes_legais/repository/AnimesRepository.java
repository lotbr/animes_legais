package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.Animes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimesRepository extends JpaRepository<Animes, Integer> {

    List<Animes> findByNomeContainingIgnoreCase(String nome);

    Page<Animes> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    List<Animes> findByRankedLessThanEqualOrderByRanked(Integer ranked);
}