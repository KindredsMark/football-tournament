package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.exception.ResourceNotFoundException;
import it.uniroma3.footballtournament.model.Player;
import it.uniroma3.footballtournament.repository.PlayerRepository;



@Service
public class PlayerService {



    /* =========================
       Dipendenze
       ========================= */


    private final PlayerRepository playerRepository;




    /* =========================
       Costruttore
       ========================= */


    public PlayerService(
            PlayerRepository playerRepository) {

        this.playerRepository = playerRepository;

    }




    /* =========================
       Tutti i giocatori
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Player> findAll() {

        return playerRepository.findAll();

    }




    /* =========================
       Giocatori paginate

       Usato dalla lista giocatori
       ========================= */


    @Transactional(readOnly = true)
    public Page<Player> findAllPaginated(
            int page,
            int size) {


        return playerRepository.findAll(
                PageRequest.of(page, size)
        );

    }




    /* =========================
       Ricerca giocatore per id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<Player> findById(Long id) {

        return playerRepository.findById(id);

    }




    /* =========================
       Recupero giocatore per id
       Usato dai controller

       Se non trovato genera
       errore gestito globalmente
       ========================= */


    @Transactional(readOnly = true)
    public Player getPlayerById(Long id) {

        return playerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Giocatore non trovato con id: " + id
                        )
                );

    }




    /* =========================
       Salvataggio
       Creazione / modifica giocatore
       Modifica stato sistema
       ========================= */


    @Transactional
    public Player save(Player player) {

        return playerRepository.save(player);

    }




    /* =========================
       Eliminazione
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        playerRepository.deleteById(id);

    }


}