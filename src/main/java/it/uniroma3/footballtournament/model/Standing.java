package it.uniroma3.footballtournament.model;

public class Standing {

    /* =========================
       Attributi
       ========================= */

    private Team team;

    private int played;

    private int wins;

    private int draws;

    private int losses;

    private int goalsFor;

    private int goalsAgainst;

    private int points;


    /* =========================
       Costruttore
       ========================= */

    public Standing(Team team) {

        this.team = team;

    }


    /* =========================
       Getter e Setter
       ========================= */

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }


    public int getPlayed() {
        return played;
    }

    public void setPlayed(int played) {
        this.played = played;
    }


    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }


    public int getDraws() {
        return draws;
    }

    public void setDraws(int draws) {
        this.draws = draws;
    }


    public int getLosses() {
        return losses;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }


    public int getGoalsFor() {
        return goalsFor;
    }

    public void setGoalsFor(int goalsFor) {
        this.goalsFor = goalsFor;
    }


    public int getGoalsAgainst() {
        return goalsAgainst;
    }

    public void setGoalsAgainst(int goalsAgainst) {
        this.goalsAgainst = goalsAgainst;
    }


    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }


    /* =========================
       Metodi di utilità
       ========================= */

    public void addWin() {

        this.played++;
        this.wins++;
        this.points += 3;

    }


    public void addDraw() {

        this.played++;
        this.draws++;
        this.points += 1;

    }


    public void addLoss() {

        this.played++;
        this.losses++;

    }


    public void addGoalsFor(int goals) {

        this.goalsFor += goals;

    }


    public void addGoalsAgainst(int goals) {

        this.goalsAgainst += goals;

    }

}