package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneroRepository extends JpaRepository<Genero, Integer> {
}
