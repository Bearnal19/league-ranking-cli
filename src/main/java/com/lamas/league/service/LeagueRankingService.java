package com.lamas.league.service;

import com.lamas.league.domain.MatchResult;
import com.lamas.league.domain.Team;
import com.lamas.league.domain.TeamStanding;

import java.util.*;

public class LeagueRankingService {

    public List<TeamStanding> calculateStandings(List<MatchResult> matches) {
        Map<Team, Integer> table = new HashMap<>();

        for (MatchResult match : matches) {
            updatePoints(table, match);
        }

        List<TeamStanding> standings = buildStandings(table);

        sortStandings(standings);

        assignRanks(standings);

        return standings;
    }

    private void updatePoints(Map<Team, Integer> table, MatchResult match) {
        Team home = match.homeTeam();
        Team away = match.awayTeam();

        int homeScore = match.homeScore();
        int awayScore = match.awayScore();

        if (homeScore > awayScore) {
            addPoints(table, home, 3);
            addPoints(table, away, 0);
        } else if (homeScore < awayScore) {
            addPoints(table, away, 3);
            addPoints(table, home, 0);
        } else { //tie
            addPoints(table, home, 1);
            addPoints(table, away, 1);
        }
    }

    private void addPoints(Map<Team, Integer> table, Team team, int points) {
        table.put(team, table.getOrDefault(team, 0) + points);
    }

    private List<TeamStanding> buildStandings(Map<Team, Integer> table) {
        List<TeamStanding> standings = new ArrayList<>();

        for (Map.Entry<Team, Integer> entry : table.entrySet()) {
            standings.add(new TeamStanding(
                    entry.getKey().name(),
                    entry.getValue()
            ));
        }

        return standings;
    }

    private void sortStandings(List<TeamStanding> standings) {
        Comparator<TeamStanding> comparator =
                Comparator.comparingInt(TeamStanding::getPoints)
                        .reversed()
                        .thenComparing(TeamStanding::getTeamName);

        standings.sort(comparator);
    }

    /**
     * Assigns ranks to teams based on points.
     * Teams with equal points share the same rank.
     * Subsequent ranks are skipped accordingly.
     */
    private void assignRanks(List<TeamStanding> standings) {
        int currentRank = 1;

        for (int i = 0; i < standings.size(); i++) {
            if (i == 0) {
                standings.get(i).setRank(currentRank);
                continue;
            }

            TeamStanding current = standings.get(i);
            TeamStanding previous = standings.get(i - 1);

            if (current.getPoints() < previous.getPoints()) {
                currentRank = i + 1;
            }

            current.setRank(currentRank);
        }
    }
}