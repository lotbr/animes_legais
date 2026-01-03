package com.ips.tpsi.animes_legais.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "anime_status")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnimeStatus {

    @EmbeddedId
    private AnimeStatusId id;

    private Integer quantidade;
}
