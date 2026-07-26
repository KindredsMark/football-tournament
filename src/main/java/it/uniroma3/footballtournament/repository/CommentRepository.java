package it.uniroma3.footballtournament.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.footballtournament.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {


    /* =========================
       Commenti di una partita
       ========================= */

    List<Comment> findByMatchId(Long matchId);


}