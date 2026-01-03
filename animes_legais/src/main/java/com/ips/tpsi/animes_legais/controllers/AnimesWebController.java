package com.ips.tpsi.animes_legais.controllers;

import com.ips.tpsi.animes_legais.entities.Animes;
import com.ips.tpsi.animes_legais.repository.AnimesRepository;
import com.ips.tpsi.animes_legais.repository.GeneroRepository;
import com.ips.tpsi.animes_legais.repository.ProducerRepository;
import com.ips.tpsi.animes_legais.repository.StudioRepository;
import com.ips.tpsi.animes_legais.repository.TypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/animes")
@RequiredArgsConstructor
public class AnimesWebController {

    private final AnimesRepository animeRepository;
    private final TypeRepository typeRepository;
    private final GeneroRepository generoRepository;
    private final ProducerRepository producerRepository;
    private final StudioRepository studioRepository;

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("anime", new Animes());
        model.addAttribute("types", typeRepository.findAll());
        model.addAttribute("generos", generoRepository.findAll());
        model.addAttribute("producers", producerRepository.findAll());
        model.addAttribute("studios", studioRepository.findAll());
        return "animes/form";
    }

    @GetMapping("/search")
    public String searchAnimes(@RequestParam String nome, 
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "9") int size,
                               Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("malId").ascending());
        Page<Animes> animes = animeRepository.findByNomeContainingIgnoreCase(nome, pageable);
        model.addAttribute("animes", animes);
        model.addAttribute("searchQuery", nome);
        return "animes/search";
    }

    @GetMapping
    public String listAnimes(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "9") int size,
                             Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("malId").ascending());
        Page<Animes> animes = animeRepository.findAll(pageable);
        model.addAttribute("animes", animes);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", animes.getTotalPages());
        model.addAttribute("totalItems", animes.getTotalElements());
        return "animes/list";
    }

    @PostMapping
    public String createAnime(@ModelAttribute Animes anime) {
        animeRepository.save(anime);
        return "redirect:/animes/" + anime.getMalId();
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model) {
        return animeRepository.findById(id)
                .map(anime -> {
                    model.addAttribute("anime", anime);
                    model.addAttribute("types", typeRepository.findAll());
                    model.addAttribute("generos", generoRepository.findAll());
                    model.addAttribute("producers", producerRepository.findAll());
                    model.addAttribute("studios", studioRepository.findAll());
                    return "animes/form";
                })
                .orElse("redirect:/animes");
    }

    @GetMapping("/{id}/delete")
    public String deleteAnime(@PathVariable Integer id) {
        if (animeRepository.existsById(id)) {
            animeRepository.deleteById(id);
        }
        return "redirect:/animes";
    }

    @GetMapping("/{id}")
    public String viewAnime(@PathVariable Integer id, Model model) {
        return animeRepository.findById(id)
                .map(anime -> {
                    model.addAttribute("anime", anime);
                    return "animes/detail";
                })
                .orElse("redirect:/animes");
    }

    @PostMapping("/{id}")
    public String updateAnime(@PathVariable Integer id, @ModelAttribute Animes animeDetails) {
        return animeRepository.findById(id)
                .map(anime -> {
                    anime.setNome(animeDetails.getNome());
                    anime.setEpisodios(animeDetails.getEpisodios());
                    anime.setDuration(animeDetails.getDuration());
                    anime.setAired(animeDetails.getAired());
                    anime.setRanked(animeDetails.getRanked());
                    anime.setRating(animeDetails.getRating());
                    anime.setType(animeDetails.getType());
                    animeRepository.save(anime);
                    return "redirect:/animes/" + id;
                })
                .orElse("redirect:/animes");
    }
}
