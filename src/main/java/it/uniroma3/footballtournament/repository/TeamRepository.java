package it.uniroma3.footballtournament.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.footballtournament.model.Team;


public interface TeamRepository extends JpaRepository<Team, Long> {


    List<Team> findByNameContainingIgnoreCase(String name);


}