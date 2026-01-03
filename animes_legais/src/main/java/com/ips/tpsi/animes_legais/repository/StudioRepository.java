package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.Studio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudioRepository extends JpaRepository<Studio, Integer> {
}
