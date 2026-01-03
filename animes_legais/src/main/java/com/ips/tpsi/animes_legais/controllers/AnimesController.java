package com.ips.tpsi.animes_legais.controllers;

import com.ips.tpsi.animes_legais.entities.Animes;
import com.ips.tpsi.animes_legais.repository.AnimesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animes")
@RequiredArgsConstructor
public class AnimesController {

    private final AnimesRepository animeRepository;

    @GetMapping("/viado")
    public List<Animes> getAllAnimes() {
        return animeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Animes> getAnimeById(@PathVariable Integer id) {
        return animeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Animes> searchByNome(@RequestParam String nome) {
        return animeRepository.findByNomeContainingIgnoreCase(nome);
    }

    @GetMapping("/ranked")
    public List<Animes> getByRanking(@RequestParam Integer max) {
        return animeRepository.findByRankedLessThanEqualOrderByRanked(max);
    }

    @PostMapping
    public Animes createAnime(@RequestBody Animes anime) {
        return animeRepository.save(anime);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Animes> updateAnime(@PathVariable Integer id, @RequestBody Animes animeDetails) {
        return animeRepository.findById(id)
                .map(anime -> {
                    anime.setNome(animeDetails.getNome());
                    anime.setEpisodios(animeDetails.getEpisodios());
                    anime.setDuration(animeDetails.getDuration());
                    anime.setAired(animeDetails.getAired());
                    anime.setRanked(animeDetails.getRanked());
                    anime.setRating(animeDetails.getRating());
                    anime.setType(animeDetails.getType());
                    return ResponseEntity.ok(animeRepository.save(anime));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnime(@PathVariable Integer id) {
        if (animeRepository.existsById(id)) {
            animeRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}