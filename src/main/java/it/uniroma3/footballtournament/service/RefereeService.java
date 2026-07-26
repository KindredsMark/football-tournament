package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.exception.ResourceNotFoundException;
import it.uniroma3.footballtournament.model.Referee;
import it.uniroma3.footballtournament.repository.RefereeRepository;



@Service
public class RefereeService {



    /* =========================
       Dipendenze
       ========================= */


    private final RefereeRepository refereeRepository;




    /* =========================
       Costruttore
       ========================= */


    public RefereeService(
            RefereeRepository refereeRepository) {

        this.refereeRepository = refereeRepository;

    }




    /* =========================
       Tutti gli arbitri
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Referee> findAll() {

        return refereeRepository.findAll();

    }




    /* =========================
       Ricerca arbitro per id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Referee> findById(Long id) {

        return refereeRepository.findById(id);

    }




    /* =========================
       Recupero arbitro per id
       Usato dai controller

       Se non trovato genera
       errore gestito globalmente
       ========================= */


    @Transactional(readOnly = true)
    public Referee getRefereeById(Long id) {

        return refereeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Arbitro non trovato con id: " + id
                        )
                );

    }




    /* =========================
       Salvataggio
       Creazione / modifica arbitro
       Modifica stato sistema
       ========================= */


    @Transactional
    public Referee save(Referee referee) {

        return refereeRepository.save(referee);

    }




    /* =========================
       Eliminazione
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        refereeRepository.deleteById(id);

    }


}