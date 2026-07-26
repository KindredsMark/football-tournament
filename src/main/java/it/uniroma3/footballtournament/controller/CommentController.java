package it.uniroma3.footballtournament.controller;

import java.security.Principal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import it.uniroma3.footballtournament.model.Comment;
import it.uniroma3.footballtournament.model.Match;
import it.uniroma3.footballtournament.model.User;
import it.uniroma3.footballtournament.service.CommentService;
import it.uniroma3.footballtournament.service.MatchService;
import it.uniroma3.footballtournament.service.UserService;

@Controller
@RequestMapping("/comments")
public class CommentController {


    /* =========================
       Dipendenze
       ========================= */

    private final CommentService commentService;
    private final MatchService matchService;
    private final UserService userService;



    /* =========================
       Costruttore
       ========================= */

    public CommentController(CommentService commentService,
                             MatchService matchService,
                             UserService userService) {

        this.commentService = commentService;
        this.matchService = matchService;
        this.userService = userService;

    }



    /* =========================
       Nuovo commento
       ========================= */

    @GetMapping("/new/{matchId}")
    public String newComment(@PathVariable Long matchId,
                             Model model) {


        Match match = matchService.getMatchById(matchId);


        if (match == null) {

            return "redirect:/matches";

        }


        Comment comment = new Comment();

        comment.setMatch(match);


        model.addAttribute("comment", comment);


        return "commentForm";

    }



    /* =========================
       Salvataggio
       ========================= */

    @PostMapping
    public String saveComment(@ModelAttribute Comment comment,
                              Principal principal) {


        User user = userService
                .findByUsername(principal.getName())
                .orElse(null);


        if (user == null) {

            return "redirect:/login";

        }


        comment.setUser(user);



        if (comment.getCreationDate() == null) {

            comment.setCreationDate(LocalDateTime.now());

        }


        commentService.save(comment);



        return "redirect:/matches/"
                + comment.getMatch().getId();

    }



    /* =========================
       Modifica commento
       ========================= */

    @GetMapping("/{id}/edit")
    public String editComment(@PathVariable Long id,
                              Principal principal,
                              Model model) {


        Comment comment =
                commentService.findById(id)
                        .orElse(null);



        if (comment == null) {

            return "redirect:/matches";

        }



        if (!comment.getUser()
                .getUsername()
                .equals(principal.getName())) {


            return "redirect:/matches/"
                    + comment.getMatch().getId();

        }



        model.addAttribute("comment", comment);


        return "commentForm";

    }



    /* =========================
       Eliminazione
       ========================= */

    @PostMapping("/{id}/delete")
    public String deleteComment(@PathVariable Long id,
                                Principal principal) {


        Comment comment =
                commentService.findById(id)
                        .orElse(null);



        if (comment == null) {

            return "redirect:/matches";

        }



        if (comment.getUser()
                .getUsername()
                .equals(principal.getName())) {


            Long matchId = comment.getMatch().getId();


            commentService.deleteById(id);


            return "redirect:/matches/" + matchId;

        }



        return "redirect:/matches/"
                + comment.getMatch().getId();

    }

}