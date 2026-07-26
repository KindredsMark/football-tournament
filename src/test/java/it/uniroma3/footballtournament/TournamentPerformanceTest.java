package it.uniroma3.footballtournament;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.service.TournamentService;



@SpringBootTest
public class TournamentPerformanceTest {



    /*
     * Test sperimentale per il confronto
     * delle strategie di caricamento JPA/Hibernate.
     *
     * Il test confronta:
     *
     * - caricamento standard tramite LAZY;
     * - caricamento ottimizzato tramite JOIN FETCH.
     *
     * L'obiettivo è analizzare il comportamento
     * di Hibernate nell'accesso alle associazioni
     * e valutare l'impatto sulle prestazioni.
     *
     * Il test non rappresenta una funzionalità
     * applicativa, ma una sperimentazione
     * relativa all'accesso ai dati richiesta
     * dal requisito sulle prestazioni.
     */



    @Autowired
    private TournamentService tournamentService;




    @Test
    @Transactional
    public void compareFetchStrategies() {



        Long tournamentId = 1L;




        // =========================
        // Strategia standard JPA
        // findById()
        // =========================


        long startLazy = System.nanoTime();



        tournamentService.findById(tournamentId)
                .ifPresent(tournament -> {


                    /*
                     * Forza il caricamento
                     * della relazione LAZY
                     */


                    tournament.getTeams()
                            .size();


                });



        long endLazy = System.nanoTime();



        long lazyTime =
                endLazy - startLazy;






        // =========================
        // Strategia JOIN FETCH
        // findWithTeamsById()
        // =========================


        long startJoin = System.nanoTime();



        tournamentService.findWithTeamsById(tournamentId)
                .ifPresent(tournament -> {


                    tournament.getTeams()
                            .size();


                });



        long endJoin = System.nanoTime();



        long joinTime =
                endJoin - startJoin;






        // =========================
        // Risultati confronto
        // =========================


        System.out.println(
                "=============================="
        );


        System.out.println(
                "Tempo LAZY: "
                        + lazyTime
                        + " ns"
        );


        System.out.println(
                "Tempo JOIN FETCH: "
                        + joinTime
                        + " ns"
        );


        System.out.println(
                "=============================="
        );


    }


}