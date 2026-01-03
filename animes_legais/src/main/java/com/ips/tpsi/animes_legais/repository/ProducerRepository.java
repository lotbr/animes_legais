package com.ips.tpsi.animes_legais.repository;

import com.ips.tpsi.animes_legais.entities.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProducerRepository extends JpaRepository<Producer, Integer> {
}
