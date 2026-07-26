package it.uniroma3.footballtournament.controller;


import it.uniroma3.footballtournament.dto.TeamSearchDTO;
import it.uniroma3.footballtournament.repository.TeamRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/teams")
public class TeamRestController {


    private final TeamRepository teamRepository;



    public TeamRestController(
            TeamRepository teamRepository) {

        this.teamRepository = teamRepository;

    }



    @GetMapping("/search")
    public List<TeamSearchDTO> searchTeams(
            @RequestParam String name) {


        return teamRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(team -> new TeamSearchDTO(
                        team.getId(),
                        team.getName(),
                        team.getCity(),
                        team.getFoundationYear()
                ))
                .toList();

    }

}