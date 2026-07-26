package it.uniroma3.footballtournament.service;


import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.footballtournament.model.Match;
import it.uniroma3.footballtournament.model.Standing;
import it.uniroma3.footballtournament.model.Team;
import it.uniroma3.footballtournament.model.Tournament;



@Service
public class StandingService {



    /* =========================
       Dipendenze
       ========================= */


    private final TournamentService tournamentService;




    /* =========================
       Costruttore
       ========================= */


    public StandingService(
            TournamentService tournamentService) {

        this.tournamentService = tournamentService;

    }




    /* =========================
       Calcolo classifica
       Operazione di sola lettura
       ========================= */


    @Transactional(readOnly = true)
    public List<Standing> calculateStandings(Long tournamentId) {


        Tournament tournament =
                tournamentService.getTournamentById(tournamentId);



        if (tournament == null) {

            return List.of();

        }



        Map<Team, Standing> standings = new HashMap<>();




        // inizializza tutte le squadre del torneo

        for (Team team : tournament.getTeams()) {

            standings.put(team, new Standing(team));

        }




        // analizza solo partite giocate

        for (Match match : tournament.getMatches()) {


            if (!"PLAYED".equals(match.getStatus())) {

                continue;

            }


            if (match.getHomeScore() == null ||
                    match.getAwayScore() == null) {

                continue;

            }




            Team homeTeam = match.getHomeTeam();

            Team awayTeam = match.getAwayTeam();



            Standing homeStanding =
                    standings.get(homeTeam);


            Standing awayStanding =
                    standings.get(awayTeam);




            if (homeStanding == null ||
                    awayStanding == null) {

                continue;

            }




            int homeGoals = match.getHomeScore();

            int awayGoals = match.getAwayScore();




            homeStanding.addGoalsFor(homeGoals);

            homeStanding.addGoalsAgainst(awayGoals);



            awayStanding.addGoalsFor(awayGoals);

            awayStanding.addGoalsAgainst(homeGoals);





            if (homeGoals > awayGoals) {


                homeStanding.addWin();

                awayStanding.addLoss();



            } else if (homeGoals < awayGoals) {


                awayStanding.addWin();

                homeStanding.addLoss();



            } else {


                homeStanding.addDraw();

                awayStanding.addDraw();


            }


        }




        return standings.values()
                .stream()
                .sorted(
                        Comparator
                                .comparing(Standing::getPoints)
                                .reversed()
                                .thenComparing(
                                        Comparator.comparing(
                                                        Standing::getGoalsFor)
                                                .reversed()
                                )
                )
                .toList();

    }


}