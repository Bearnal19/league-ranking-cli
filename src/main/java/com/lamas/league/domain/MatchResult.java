package com.lamas.league.domain;

//package com.lamas.league.domain; why not in model? Difference with domain

public class MatchResult {
    private final Team homeTeam;
    private final int homeScore;
    private final Team awayTeam;
    private final int awayScore;

    public MatchResult(Team homeTeam, int homeScore, Team awayTeam, int awayScore) {
        this.homeTeam = homeTeam;
        this.homeScore = homeScore;
        this.awayTeam = awayTeam;
        this.awayScore = awayScore;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public int getAwayScore() {
        return awayScore;
    }
}