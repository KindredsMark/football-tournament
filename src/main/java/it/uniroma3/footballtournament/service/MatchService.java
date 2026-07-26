package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.exception.ResourceNotFoundException;
import it.uniroma3.footballtournament.model.Match;
import it.uniroma3.footballtournament.repository.MatchRepository;



@Service
public class MatchService {



    /* =========================
       Dipendenze
       ========================= */


    private final MatchRepository matchRepository;




    /* =========================
       Costruttore
       ========================= */


    public MatchService(
            MatchRepository matchRepository) {

        this.matchRepository = matchRepository;

    }




    /* =========================
       Tutte le partite
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Match> findAll() {

        return matchRepository.findAll();

    }




    /* =========================
       Partite paginate

       Usato dalla lista partite
       per migliorare scalabilità
       ========================= */


    @Transactional(readOnly = true)
    public Page<Match> findAllPaginated(
            int page,
            int size) {


        return matchRepository.findAll(
                PageRequest.of(page, size)
        );

    }




    /* =========================
       Ricerca partita per id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Match> findById(Long id) {

        return matchRepository.findById(id);

    }




    /* =========================
       Recupero partita per id
       Usato dai controller

       Se non trovata genera
       errore gestito globalmente
       ========================= */


    @Transactional(readOnly = true)
    public Match getMatchById(Long id) {

        return matchRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Partita non trovata con id: " + id
                        )
                );

    }




    /* =========================
       Salvataggio
       Creazione / modifica
       Modifica stato sistema
       ========================= */


    @Transactional
    public Match save(Match match) {

        return matchRepository.save(match);

    }




    /* =========================
       Eliminazione
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        matchRepository.deleteById(id);

    }


}