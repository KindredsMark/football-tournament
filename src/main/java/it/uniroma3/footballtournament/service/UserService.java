package it.uniroma3.footballtournament.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.model.User;
import it.uniroma3.footballtournament.repository.UserRepository;



@Service
public class UserService {



    /* =========================
       Dipendenze
       ========================= */


    private final UserRepository userRepository;




    /* =========================
       Costruttore
       ========================= */


    public UserService(
            UserRepository userRepository) {

        this.userRepository = userRepository;

    }




    /* =========================
       Tutti gli utenti
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<User> findAll() {

        return userRepository.findAll();

    }




    /* =========================
       Ricerca utente per id
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {

        return userRepository.findById(id);

    }




    /* =========================
       Ricerca utente per username
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {

        return userRepository.findByUsername(username);

    }




    /* =========================
       Salvataggio utente
       Creazione / modifica
       Modifica stato sistema
       ========================= */


    @Transactional
    public User save(User user) {

        return userRepository.save(user);

    }




    /* =========================
       Eliminazione utente
       Modifica stato sistema
       ========================= */


    @Transactional
    public void deleteById(Long id) {

        userRepository.deleteById(id);

    }


}