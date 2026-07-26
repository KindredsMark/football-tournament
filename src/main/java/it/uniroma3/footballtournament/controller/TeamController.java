package it.uniroma3.footballtournament.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.footballtournament.model.Team;
import it.uniroma3.footballtournament.service.TeamService;
import jakarta.validation.Valid;

@Controller
public class TeamController {

    /* =========================
       Dipendenze
       ========================= */

    private final TeamService teamService;

    /* =========================
       Costruttore
       ========================= */

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    /* =========================
       Lista squadre paginata
       ========================= */

    @GetMapping("/teams")
    public String showTeams(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {

        /*
         * Il numero della pagina parte da zero:
         *
         * page = 0 -> prima pagina
         * page = 1 -> seconda pagina
         * page = 2 -> terza pagina
         */

        Page<Team> teamPage = teamService.findAllPaginated(page, size);

        /*
         * Inseriamo nel model sia il contenuto della pagina
         * sia l'oggetto Page completo.
         *
         * "teams" viene usato dal th:each già presente
         * nel template.
         *
         * "teamPage" servirà invece per costruire
         * i pulsanti della paginazione.
         */

        model.addAttribute("teams", teamPage.getContent());
        model.addAttribute("teamPage", teamPage);

        return "teams";
    }

    /* =========================
       Dettaglio squadra
       ========================= */

    @GetMapping("/teams/{id}")
    public String showTeam(@PathVariable Long id, Model model) {

        Team team = teamService.getTeamById(id);

        model.addAttribute("team", team);

        return "team";
    }

    /* =========================
       Nuova squadra
       ========================= */

    @GetMapping("/teams/new")
    public String showTeamForm(Model model) {

        model.addAttribute("team", new Team());

        return "teamForm";
    }

    /* =========================
       Modifica squadra
       ========================= */

    @GetMapping("/teams/{id}/edit")
    public String editTeam(@PathVariable Long id, Model model) {

        Team team = teamService.getTeamById(id);

        model.addAttribute("team", team);

        return "teamForm";
    }

    /* =========================
       Salvataggio
       ========================= */

    @PostMapping("/teams")
    public String saveTeam(@Valid @ModelAttribute Team team,
                           BindingResult bindingResult) {

        if (bindingResult.hasErrors())
            return "teamForm";

        teamService.save(team);

        return "redirect:/teams";
    }

    /* =========================
       Eliminazione
       ========================= */

    @PostMapping("/teams/{id}/delete")
    public String deleteTeam(@PathVariable Long id) {

        teamService.deleteById(id);

        return "redirect:/teams";
    }

}