package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.model.Comment;
import it.uniroma3.footballtournament.repository.CommentRepository;



@Service
public class CommentService {



    /* =========================
       Dipendenze
       ========================= */


    private final CommentRepository commentRepository;




    /* =========================
       Costruttore
       ========================= */


    public CommentService(
            CommentRepository commentRepository) {

        this.commentRepository = commentRepository;

    }




    /* =========================
       Tutti i commenti
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Comment> findAll() {

        return commentRepository.findAll();

    }




    /* =========================
       Ricerca commento per id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Comment> findById(Long id) {

        return commentRepository.findById(id);

    }




    /* =========================
       Commenti associati
       ad una partita
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Comment> findByMatchId(Long matchId) {

        return commentRepository.findByMatchId(matchId);

    }




    /* =========================
       Creazione / modifica
       Modifica stato sistema
       ========================= */


    @Transactional
    public Comment save(Comment comment) {

        return commentRepository.save(comment);

    }




    /* =========================
       Eliminazione
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        commentRepository.deleteById(id);

    }


}