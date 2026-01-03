package com.ips.tpsi.animes_legais.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "score_distribuicao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreDistribuicao {

    @EmbeddedId
    private ScoreDistribuicaoId id;

    private Integer quantidade;
}
