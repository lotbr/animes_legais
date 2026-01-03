package com.ips.tpsi.animes_legais.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "anime")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Animes {

    @Id
    @Column(name = "mal_id")
    private Integer malId;

    @Column(nullable = false)
    private String nome;

    private Integer episodios;

    private String duration;

    private String aired;

    private Integer ranked;

    private String rating;

        @ManyToOne
        @JoinColumn(name = "type_id")
        private Type type;

        @ManyToMany
        @JoinTable(name = "anime_genero",
            joinColumns = @JoinColumn(name = "anime_id"),
            inverseJoinColumns = @JoinColumn(name = "genero_id"))
        private Set<Genero> generos = new HashSet<>();

        @ManyToMany
        @JoinTable(name = "anime_producer",
            joinColumns = @JoinColumn(name = "anime_id"),
            inverseJoinColumns = @JoinColumn(name = "producer_id"))
        private Set<Producer> producers = new HashSet<>();

        @ManyToMany
        @JoinTable(name = "anime_studio",
            joinColumns = @JoinColumn(name = "anime_id"),
            inverseJoinColumns = @JoinColumn(name = "studio_id"))
        private Set<Studio> studios = new HashSet<>();

        @OneToOne(mappedBy = "anime", cascade = CascadeType.ALL, orphanRemoval = true)
        private Score score;
}