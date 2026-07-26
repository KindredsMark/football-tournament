package it.uniroma3.footballtournament.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.footballtournament.model.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {

}