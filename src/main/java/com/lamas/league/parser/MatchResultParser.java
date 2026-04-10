package com.lamas.league.parser;

import com.lamas.league.domain.MatchResult;
import com.lamas.league.domain.Team;

public class MatchResultParser {

    public MatchResult parse(String line) {
        String[] parts = line.split(",");

        TeamScore home = parsePart(parts[0]);
        TeamScore away = parsePart(parts[1]);

        return new MatchResult(
                new Team(home.name),
                home.score,
                new Team(away.name),
                away.score
        );
    }

    private TeamScore parsePart(String part) {
        String[] tokens = part.trim().split(" ");

        int score = Integer.parseInt(tokens[tokens.length - 1]);

        String name = String.join(" ",
                java.util.Arrays.copyOf(tokens, tokens.length - 1));

        return new TeamScore(name, score);
    }

    private static class TeamScore {
        String name;
        int score;

        TeamScore(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }
}