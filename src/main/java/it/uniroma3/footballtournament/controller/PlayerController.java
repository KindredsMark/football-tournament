package it.uniroma3.footballtournament.controller;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import it.uniroma3.footballtournament.model.Player;
import it.uniroma3.footballtournament.service.PlayerService;
import it.uniroma3.footballtournament.service.TeamService;

@Controller
@RequestMapping("/players")
public class PlayerController {

    /* =========================
       Dipendenze
       ========================= */

    private final PlayerService playerService;
    private final TeamService teamService;


    /* =========================
       Costruttore
       ========================= */

    public PlayerController(PlayerService playerService,
                            TeamService teamService) {

        this.playerService = playerService;
        this.teamService = teamService;

    }


    /* =========================
       Lista giocatori paginata
       ========================= */

    @GetMapping
    public String listPlayers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {


        Page<Player> playerPage =
                playerService.findAllPaginated(page, size);


        model.addAttribute(
                "players",
                playerPage.getContent()
        );


        model.addAttribute(
                "playerPage",
                playerPage
        );


        return "players";

    }


    /* =========================
       Dettaglio giocatore
       ========================= */

    @GetMapping("/{id}")
    public String showPlayer(@PathVariable Long id,
                             Model model) {


        Optional<Player> player =
                playerService.findById(id);


        if (player.isEmpty()) {

            return "redirect:/players";

        }


        model.addAttribute(
                "player",
                player.get()
        );


        return "player";

    }


    /* =========================
       Nuovo giocatore
       ========================= */

    @GetMapping("/new")
    public String newPlayer(Model model) {


        model.addAttribute(
                "player",
                new Player()
        );


        model.addAttribute(
                "teams",
                teamService.findAll()
        );


        return "playerForm";

    }


    /* =========================
       Modifica giocatore
       ========================= */

    @GetMapping("/{id}/edit")
    public String editPlayer(@PathVariable Long id,
                             Model model) {


        Optional<Player> player =
                playerService.findById(id);


        if (player.isEmpty()) {

            return "redirect:/players";

        }


        model.addAttribute(
                "player",
                player.get()
        );


        model.addAttribute(
                "teams",
                teamService.findAll()
        );


        return "playerForm";

    }


    /* =========================
       Salvataggio
       ========================= */

    @PostMapping
    public String savePlayer(@ModelAttribute Player player) {


        playerService.save(player);


        return "redirect:/players";

    }


    /* =========================
       Eliminazione
       ========================= */

    @PostMapping("/{id}/delete")
    public String deletePlayer(@PathVariable Long id) {


        playerService.deleteById(id);


        return "redirect:/players";

    }


}