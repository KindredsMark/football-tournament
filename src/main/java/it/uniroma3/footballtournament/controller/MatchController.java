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

import it.uniroma3.footballtournament.model.Match;
import it.uniroma3.footballtournament.service.CommentService;
import it.uniroma3.footballtournament.service.MatchService;
import it.uniroma3.footballtournament.service.RefereeService;
import it.uniroma3.footballtournament.service.TeamService;
import it.uniroma3.footballtournament.service.TournamentService;
import jakarta.validation.Valid;


@Controller
public class MatchController {


    /* =========================
       Dipendenze
       ========================= */


    private final MatchService matchService;
    private final TournamentService tournamentService;
    private final TeamService teamService;
    private final RefereeService refereeService;
    private final CommentService commentService;




    /* =========================
       Costruttore
       ========================= */


    public MatchController(MatchService matchService,
                           TournamentService tournamentService,
                           TeamService teamService,
                           RefereeService refereeService,
                           CommentService commentService) {

        this.matchService = matchService;
        this.tournamentService = tournamentService;
        this.teamService = teamService;
        this.refereeService = refereeService;
        this.commentService = commentService;

    }




    /* =========================
       Lista partite paginata
       ========================= */


    @GetMapping("/matches")
    public String showMatches(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {


        Page<Match> matchPage =
                matchService.findAllPaginated(page, size);



        model.addAttribute(
                "matches",
                matchPage.getContent()
        );



        model.addAttribute(
                "matchPage",
                matchPage
        );



        return "matches";

    }





    /* =========================
       Dettaglio partita
       ========================= */


    @GetMapping("/matches/{id}")
    public String showMatch(@PathVariable Long id,
                            Model model) {


        Match match = matchService.getMatchById(id);


        model.addAttribute(
                "match",
                match
        );



        model.addAttribute(
                "comments",
                commentService.findByMatchId(id)
        );



        return "match";

    }





    /* =========================
       Nuova partita
       ========================= */


    @GetMapping("/matches/new")
    public String showMatchForm(Model model) {


        model.addAttribute(
                "match",
                new Match()
        );


        loadFormData(model);


        return "matchForm";

    }





    /* =========================
       Modifica partita
       ========================= */


    @GetMapping("/matches/{id}/edit")
    public String editMatch(@PathVariable Long id,
                            Model model) {


        Match match = matchService.getMatchById(id);



        model.addAttribute(
                "match",
                match
        );


        loadFormData(model);


        return "matchForm";

    }





    /* =========================
       Salvataggio
       ========================= */


    @PostMapping("/matches")
    public String saveMatch(@Valid @ModelAttribute Match match,
                            BindingResult bindingResult,
                            Model model) {


        if (bindingResult.hasErrors()) {


            loadFormData(model);


            return "matchForm";

        }



        matchService.save(match);


        return "redirect:/matches";

    }





    /* =========================
       Eliminazione
       ========================= */


    @PostMapping("/matches/{id}/delete")
    public String deleteMatch(@PathVariable Long id) {


        matchService.deleteById(id);


        return "redirect:/matches";

    }





    /* =========================
       Dati per form
       ========================= */


    private void loadFormData(Model model) {


        model.addAttribute(
                "tournaments",
                tournamentService.findAll()
        );


        model.addAttribute(
                "teams",
                teamService.findAll()
        );


        model.addAttribute(
                "referees",
                refereeService.findAll()
        );

    }


}