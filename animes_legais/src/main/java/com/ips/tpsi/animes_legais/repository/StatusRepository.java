package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusRepository extends JpaRepository<Status, Integer> {
}
