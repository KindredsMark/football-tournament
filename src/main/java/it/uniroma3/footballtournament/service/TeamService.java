package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.exception.ResourceNotFoundException;
import it.uniroma3.footballtournament.model.Team;
import it.uniroma3.footballtournament.repository.TeamRepository;



@Service
public class TeamService {



    /* =========================
       Dipendenze
       ========================= */


    private final TeamRepository teamRepository;




    /* =========================
       Costruttore
       ========================= */


    public TeamService(
            TeamRepository teamRepository) {

        this.teamRepository = teamRepository;

    }




    /* =========================
       Tutte le squadre
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Team> findAll() {

        return teamRepository.findAll();

    }




    /* =========================
       Squadre paginate

       Usato dalla lista squadre
       con Spring Data Pageable
       ========================= */


    @Transactional(readOnly = true)
    public Page<Team> findAllPaginated(
            int page,
            int size) {


        return teamRepository.findAll(
                PageRequest.of(page, size)
        );

    }




    /* =========================
       Ricerca squadra per id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Team> findById(Long id) {

        return teamRepository.findById(id);

    }




    /* =========================
       Recupero squadra per id
       Usato dai controller

       Se non trovata genera
       errore gestito globalmente
       ========================= */


    @Transactional(readOnly = true)
    public Team getTeamById(Long id) {

        return teamRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Squadra non trovata con id: " + id
                        )
                );

    }




    /* =========================
       Ricerca squadre per lista id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Team> findAllById(List<Long> ids) {

        return teamRepository.findAllById(ids);

    }




    /* =========================
       Salvataggio
       Creazione / modifica squadra
       Modifica stato sistema
       ========================= */


    @Transactional
    public Team save(Team team) {

        return teamRepository.save(team);

    }




    /* =========================
       Eliminazione
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        teamRepository.deleteById(id);

    }


}