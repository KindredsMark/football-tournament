package it.uniroma3.footballtournament.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import it.uniroma3.footballtournament.model.Tournament;



public interface TournamentRepository
        extends JpaRepository<Tournament, Long> {



    /* =========================
       Recupero torneo con squadre
       tramite JOIN FETCH

       Evita caricamenti multipli
       di collezioni List
       ========================= */


    @Query("""
            SELECT t
            FROM Tournament t
            LEFT JOIN FETCH t.teams
            WHERE t.id = :id
            """)
    Optional<Tournament> findWithTeamsById(Long id);


}