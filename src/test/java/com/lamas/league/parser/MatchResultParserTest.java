package com.lamas.league.parser;

import com.lamas.league.domain.MatchResult;
import com.lamas.league.domain.Team;
import com.lamas.league.domain.TeamStanding;
import com.lamas.league.service.LeagueRankingService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MatchResultParserTest {

    @Test
    void shouldParseMatchResultCorrectly() {
        MatchResultParser parser = new MatchResultParser();

        MatchResult result = parser.parse("Corgis 1, Pitbulls 0");

        assertEquals("Corgis", result.homeTeam().name());
        assertEquals(1, result.homeScore());
        assertEquals("Pitbulls", result.awayTeam().name());
        assertEquals(0, result.awayScore());
    }

    @Test
    void shouldHandleTeamNamesWithSpaces() {
        MatchResultParser parser = new MatchResultParser();
        MatchResult result = parser.parse("Corgis 2, Pitbulls 1");

        assertEquals("Corgis", result.homeTeam().name());
        assertEquals("Pitbulls", result.awayTeam().name());
    }

    @Test
    void shouldCalculateSampleStandingsCorrectly() {
        List<TeamStanding> result = getTeamStandings();

        assertEquals("Huskies", result.get(0).getTeamName());
        assertEquals(7, result.get(0).getPoints());
        assertEquals(1, result.get(0).getRank());

        assertEquals("Corgis", result.get(1).getTeamName());
        assertEquals(4, result.get(1).getPoints());
        assertEquals(2, result.get(1).getRank());

        assertEquals("Pitbulls", result.get(2).getTeamName());
        assertEquals(2, result.get(2).getPoints());
        assertEquals(3, result.get(2).getRank());

        assertEquals("Beagles", result.get(3).getTeamName());
        assertEquals(0, result.get(3).getPoints());
        assertEquals(4, result.get(3).getRank());
    }

    private static List<TeamStanding> getTeamStandings() {
        LeagueRankingService service = new LeagueRankingService();

        List<MatchResult> matches = List.of(
                new MatchResult(new Team("Corgis"), 3, new Team("Pitbulls"), 3),
                new MatchResult(new Team("Huskies"), 1, new Team("Corgis"), 0),
                new MatchResult(new Team("Pitbulls"), 1, new Team("Huskies"), 1),
                new MatchResult(new Team("Huskies"), 3, new Team("Pitbulls"), 1),
                new MatchResult(new Team("Corgis"), 4, new Team("Beagles"), 0)
        );

        return service.calculateStandings(matches);
    }

}