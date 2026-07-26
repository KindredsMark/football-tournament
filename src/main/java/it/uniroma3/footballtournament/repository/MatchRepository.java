package it.uniroma3.footballtournament.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.footballtournament.model.Match;

public interface MatchRepository extends JpaRepository<Match, Long> {

}