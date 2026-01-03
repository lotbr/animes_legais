package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.AnimeStatus;
import com.ips.tpsi.animes_legais.entities.AnimeStatusId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnimeStatusRepository extends JpaRepository<AnimeStatus, AnimeStatusId> {
}
