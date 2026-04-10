# League Ranking CLI
A command-line application that calculates league standings based on match results.

---

## How to Run

### 1. Build the project

```
mvn clean install
```

### 2. Run with input
```
java -cp target/league-ranking-cli-1.0-SNAPSHOT.jar com.lamas.league.cli.LeagueRankingApplication < input.txt
```
---

## Input Format

Each line represents a match result:
```
Corgis 1, Pitbulls 2
```
---

## Output Format

1. Corgis, 6 pts
2. Pitbulls, 5 pts
3. Huskies, 1 pt

---

## Scoring Rules

* Win → 3 points
* Draw → 1 point
* Loss → 0 points

---

## Ranking Rules

* Teams are sorted by total points (descending)
* Ties are broken alphabetically
* Teams with equal points share the same rank
* Ranking positions are skipped after ties (e.g., 1, 2, 2, 4)

---

## Testing

Run tests with:
```
mvn test
```
---

