package com.ips.tpsi.animes_legais.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "score")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Score {

    @Id
    @Column(name = "anime_id")
    private Integer animeId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "anime_id")
    private Animes anime;

    @Column(precision = 3, scale = 2)
    private BigDecimal score;
}
