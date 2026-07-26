package it.uniroma3.footballtournament.controller;


import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.footballtournament.model.Tournament;
import it.uniroma3.footballtournament.service.StandingService;
import it.uniroma3.footballtournament.service.TeamService;
import it.uniroma3.footballtournament.service.TournamentService;

import jakarta.validation.Valid;



@Controller
public class TournamentController {



    /* =========================
       Dipendenze
       ========================= */


    private final TournamentService tournamentService;

    private final TeamService teamService;

    private final StandingService standingService;




    /* =========================
       Costruttore
       ========================= */


    public TournamentController(
            TournamentService tournamentService,
            TeamService teamService,
            StandingService standingService) {


        this.tournamentService = tournamentService;

        this.teamService = teamService;

        this.standingService = standingService;

    }




    /* =========================
       Lista tornei
       ========================= */


    @GetMapping("/tournaments")
    public String showTournaments(Model model) {


        model.addAttribute(
                "tournaments",
                tournamentService.findAll()
        );


        return "tournaments";

    }




    /* =========================
       Dettaglio torneo
       ========================= */


    @GetMapping("/tournaments/{id}")
    public String showTournament(
            @PathVariable Long id,
            Model model) {


        Tournament tournament =
                tournamentService.getTournamentById(id);



        model.addAttribute(
                "tournament",
                tournament
        );



        model.addAttribute(
                "matches",
                tournament.getMatches()
        );



        model.addAttribute(
                "standings",
                standingService.calculateStandings(id)
        );



        return "tournament";

    }




    /* =========================
       Nuovo torneo
       ========================= */


    @GetMapping("/tournaments/new")
    public String showTournamentForm(Model model) {


        model.addAttribute(
                "tournament",
                new Tournament()
        );


        model.addAttribute(
                "teams",
                teamService.findAll()
        );


        return "tournamentForm";

    }




    /* =========================
       Modifica torneo
       ========================= */


    @GetMapping("/tournaments/{id}/edit")
    public String editTournament(
            @PathVariable Long id,
            Model model) {


        Tournament tournament =
                tournamentService.getTournamentById(id);



        model.addAttribute(
                "tournament",
                tournament
        );



        model.addAttribute(
                "teams",
                teamService.findAll()
        );



        return "tournamentForm";

    }




    /* =========================
       Salvataggio
       ========================= */


    @PostMapping("/tournaments")
    public String saveTournament(
            @Valid @ModelAttribute Tournament tournament,
            BindingResult bindingResult,
            @RequestParam(required = false) List<Long> teamIds,
            Model model) {



        if (bindingResult.hasErrors()) {


            model.addAttribute(
                    "teams",
                    teamService.findAll()
            );


            return "tournamentForm";

        }




        if (teamIds != null) {


            tournament.setTeams(
                    teamService.findAllById(teamIds)
            );

        }




        tournamentService.save(tournament);



        return "redirect:/tournaments";

    }




    /* =========================
       Eliminazione
       ========================= */


    @PostMapping("/tournaments/{id}/delete")
    public String deleteTournament(
            @PathVariable Long id) {


        tournamentService.deleteById(id);


        return "redirect:/tournaments";

    }


}