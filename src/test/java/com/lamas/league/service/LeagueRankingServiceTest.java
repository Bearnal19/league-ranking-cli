package com.lamas.league.service;

import com.lamas.league.domain.MatchResult;
import com.lamas.league.domain.Team;
import com.lamas.league.domain.TeamStanding;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LeagueRankingServiceTest {

    private final LeagueRankingService service = new LeagueRankingService();

    @Test
    void shouldCalculateStandingsWithoutTies() {
        List<MatchResult> matches = List.of(
                new MatchResult(new Team("A"), 3, new Team("B"), 0),
                new MatchResult(new Team("A"), 2, new Team("C"), 0),
                new MatchResult(new Team("B"), 1, new Team("C"), 0)
        );

        List<TeamStanding> result = service.calculateStandings(matches);

        assertEquals("A", result.get(0).getTeamName());
        assertEquals(6, result.get(0).getPoints());
        assertEquals(1, result.get(0).getRank());

        assertEquals("B", result.get(1).getTeamName());
        assertEquals(3, result.get(1).getPoints());
        assertEquals(2, result.get(1).getRank());

        assertEquals("C", result.get(2).getTeamName());
        assertEquals(0, result.get(2).getPoints());
        assertEquals(3, result.get(2).getRank());
    }

    @Test
    void shouldAssignSameRankForTies() {
        List<MatchResult> matches = List.of(
                new MatchResult(new Team("A"), 1, new Team("B"), 1),
                new MatchResult(new Team("C"), 1, new Team("D"), 1)
        );

        List<TeamStanding> result = service.calculateStandings(matches);

        assertEquals(1, result.get(0).getRank());
        assertEquals(1, result.get(1).getRank());
        assertEquals(1, result.get(2).getRank());
        assertEquals(1, result.get(3).getRank());
    }

    @Test
    void shouldSkipRanksAfterTie() {
        List<MatchResult> matches = List.of(
                new MatchResult(new Team("A"), 3, new Team("B"), 0),
                new MatchResult(new Team("C"), 1, new Team("D"), 1)
        );

        List<TeamStanding> result = service.calculateStandings(matches);

        assertEquals(1, result.get(0).getRank());
        assertEquals(2, result.get(1).getRank());
        assertEquals(2, result.get(2).getRank());
        assertEquals(4, result.get(3).getRank()); //skipping due to tie
    }
}