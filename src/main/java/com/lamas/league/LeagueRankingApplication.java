package com.lamas.league;

import com.lamas.league.domain.MatchResult;
import com.lamas.league.domain.TeamStanding;
import com.lamas.league.parser.MatchResultParser;
import com.lamas.league.service.LeagueRankingService;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class LeagueRankingApplication {

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        MatchResultParser parser = new MatchResultParser();
        LeagueRankingService service = new LeagueRankingService();

        List<MatchResult> matches = new ArrayList<>();

        String line;
        while ((line = reader.readLine()) != null && !line.isBlank()) {
            matches.add(parser.parse(line));
        }

        List<TeamStanding> standings = service.calculateStandings(matches);

        printStandings(standings);
    }

    private static void printStandings(List<TeamStanding> standings) {
        for (TeamStanding s : standings) {
            String ptsLabel = s.getPoints() == 1 ? "pt" : "pts";

            System.out.println(
                    s.getRank() + ". " +
                            s.getTeamName() + ", " +
                            s.getPoints() + " " + ptsLabel
            );
        }
    }
}