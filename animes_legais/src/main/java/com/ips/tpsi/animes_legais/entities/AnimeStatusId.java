package com.ips.tpsi.animes_legais.entities;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnimeStatusId implements Serializable {
    private Integer animeId;
    private Integer statusId;
}
