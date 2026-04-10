package com.lamas.league.parser;

import com.lamas.league.domain.MatchResult;
import com.lamas.league.domain.Team;

public class MatchResultParser {

    public MatchResult parse(String line) {
        String[] parts = line.split(",");

        String homePart = parts[0].trim();
        String awayPart = parts[1].trim();

        String[] homeTokens = homePart.split(" ");
        int homeScore = Integer.parseInt(homeTokens[homeTokens.length - 1]);

        String homeName = String.join(" ",
                java.util.Arrays.copyOf(homeTokens, homeTokens.length - 1));

        String[] awayTokens = awayPart.split(" ");
        int awayScore = Integer.parseInt(awayTokens[awayTokens.length - 1]);

        String awayName = String.join(" ",
                java.util.Arrays.copyOf(awayTokens, awayTokens.length - 1));

        return new MatchResult(
                new Team(homeName),
                homeScore,
                new Team(awayName),
                awayScore
        );
    }
}