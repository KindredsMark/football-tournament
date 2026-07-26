package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.exception.ResourceNotFoundException;
import it.uniroma3.footballtournament.model.Tournament;
import it.uniroma3.footballtournament.repository.TournamentRepository;



@Service
public class TournamentService {



    /* =========================
       Dipendenze
       ========================= */


    private final TournamentRepository tournamentRepository;




    /* =========================
       Costruttore
       ========================= */


    public TournamentService(
            TournamentRepository tournamentRepository) {

        this.tournamentRepository = tournamentRepository;

    }




    /* =========================
       Lista tornei
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Tournament> findAll() {

        return tournamentRepository.findAll();

    }




    /* =========================
       Ricerca torneo per ID
       Strategia standard JPA
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Tournament> findById(Long id) {

        return tournamentRepository.findById(id);

    }




    /* =========================
       Ricerca torneo con squadre
       Strategia JOIN FETCH

       Usato per analisi
       prestazioni JPA
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Tournament> findWithTeamsById(Long id) {

        return tournamentRepository.findWithTeamsById(id);

    }




    /* =========================
       Recupero torneo per ID
       Usato dai controller

       Se non trovato genera
       errore gestito globalmente
       ========================= */


    @Transactional(readOnly = true)
    public Tournament getTournamentById(Long id) {

        return tournamentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Torneo non trovato con id: " + id
                        )
                );

    }




    /* =========================
       Salvataggio torneo
       Creazione / modifica
       Modifica stato sistema
       ========================= */


    @Transactional
    public Tournament save(Tournament tournament) {

        return tournamentRepository.save(tournament);

    }




    /* =========================
       Eliminazione torneo
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        tournamentRepository.deleteById(id);

    }


}