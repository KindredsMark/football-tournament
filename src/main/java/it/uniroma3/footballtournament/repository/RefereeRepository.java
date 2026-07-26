package it.uniroma3.footballtournament.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.footballtournament.model.Referee;

public interface RefereeRepository extends JpaRepository<Referee, Long> {

}