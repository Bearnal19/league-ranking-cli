package com.lamas.league.domain;

public class TeamStanding {
    private final String teamName;
    private final int points;
    private int rank;

    public TeamStanding(String teamName, int points) {
        this.teamName = teamName;
        this.points = points;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getPoints() {
        return points;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
}