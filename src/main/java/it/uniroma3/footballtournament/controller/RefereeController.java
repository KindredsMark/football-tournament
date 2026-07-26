package it.uniroma3.footballtournament.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import it.uniroma3.footballtournament.model.Referee;
import it.uniroma3.footballtournament.service.RefereeService;
import jakarta.validation.Valid;

@Controller
public class RefereeController {

    /* =========================
       Dipendenze
       ========================= */

    private final RefereeService refereeService;

    /* =========================
       Costruttore
       ========================= */

    public RefereeController(RefereeService refereeService) {
        this.refereeService = refereeService;
    }

    /* =========================
       Lista arbitri
       ========================= */

    @GetMapping("/referees")
    public String showReferees(Model model) {

        model.addAttribute("referees", refereeService.findAll());

        return "referees";
    }

    /* =========================
       Dettaglio arbitro
       ========================= */

    @GetMapping("/referees/{id}")
    public String showReferee(@PathVariable Long id, Model model) {

        Referee referee = refereeService.getRefereeById(id);

        if (referee == null)
            return "redirect:/referees";

        model.addAttribute("referee", referee);

        return "referee";
    }

    /* =========================
       Nuovo arbitro
       ========================= */

    @GetMapping("/referees/new")
    public String showRefereeForm(Model model) {

        model.addAttribute("referee", new Referee());

        return "refereeForm";
    }

    /* =========================
       Modifica arbitro
       ========================= */

    @GetMapping("/referees/{id}/edit")
    public String editReferee(@PathVariable Long id, Model model) {

        Referee referee = refereeService.getRefereeById(id);

        if (referee == null)
            return "redirect:/referees";

        model.addAttribute("referee", referee);

        return "refereeForm";
    }

    /* =========================
       Salvataggio
       ========================= */

    @PostMapping("/referees")
    public String saveReferee(@Valid @ModelAttribute Referee referee,
                              BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "refereeForm";
        }

        refereeService.save(referee);

        return "redirect:/referees";
    }

    /* =========================
       Eliminazione
       ========================= */

    @PostMapping("/referees/{id}/delete")
    public String deleteReferee(@PathVariable Long id) {

        refereeService.deleteById(id);

        return "redirect:/referees";
    }

}