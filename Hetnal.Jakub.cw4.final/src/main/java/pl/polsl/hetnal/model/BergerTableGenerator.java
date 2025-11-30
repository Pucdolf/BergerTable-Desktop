package pl.polsl.hetnal.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import lombok.NoArgsConstructor;


/**
 * Generates a single round-robin (Berger) schedule using the classic "circle method".
 * Implements the ScheduleGenerator interface.
 * If the number of teams is odd, a BYE placeholder is inserted and BYE-pairs are 
 * also displayed in output (the team having BYE skips that round).
 
 * @author Jakub Hetnal
 * @version 3.0
 */
@NoArgsConstructor
public class BergerTableGenerator implements ScheduleGenerator {

    
    /**
     * Generates a Berger-style round-robin schedule in a legacy string format.
     * 
     * This method delegates to generateStructed(List) to create
     * a structed schedule Round / Match records and then
     * maps it to a {@code List<List<String>>} where each inner list contains
     * human-readable labels for matches (e.g "Team A - Team B".
     * 
     * @param teamNames list of team names; contain at least two unique, non-blank names
     * @return list of rounds, where each round is a list of match labels
     * @throws InvalidInputException if the input list is null, has fewer
     * than two elements, contains blank names, or duplicated names (case-insensitive)
     */
    @Override
    public List<List<String>> generate(List<String> teamNames) throws InvalidInputException {
        var rounds = generateStructured(teamNames);

        return rounds.stream()
                .map(round -> round.matches()
                        .stream()
                        .map(Match::label)  
                        .toList())         
                .toList();
    }

    /**
     * Generates structured Berger schedule using records (Round, Match, Team).
     * The algorithm:
     * Validates the input team names.
     * Builds a list of Team objects, adding Team#BYE
     * if the number of teams is odd.
     * Applies the "circle method" to produce n-1 rounds, each containing n/2 matches.
     *
     * @param teamNames list of team names; must contain at least two unique, non-blank names
     * @return list of Round objects representing the full schedule
     * @throws InvalidInputException if validation of teamNames fails
     */
    public List<Round> generateStructured(List<String> teamNames) throws InvalidInputException {
        validate(teamNames);

        List<Team> teams = new ArrayList<>(teamNames.size());
        int id = 0;
        for (String name : teamNames) {
            teams.add(new Team(id++, name.trim()));
        }

        boolean hadOdd = false;
        if (teams.size() % 2 != 0) {
            teams.add(Team.BYE); 
            hadOdd = true; 
        }

        int n = teams.size();
        int roundsCount = n - 1;

        Team fixed = teams.get(0);
        List<Team> rotating = new ArrayList<>(teams.subList(1, n));

        List<Round> rounds = new ArrayList<>(roundsCount);

        for (int roundNo = 1; roundNo <= roundsCount; roundNo++) {
            List<Match> matches = new ArrayList<>(n / 2);

            Team a;
            Team b;
            if (roundNo % 2 == 1) {
                a = fixed;
                b = rotating.get(rotating.size() - 1);
            } else {
                a = rotating.get(rotating.size() - 1);
                b = fixed;
            }
            matches.add(new Match(a, b)); 

            for (int i = 0; i < (rotating.size() / 2); i++) {
                Team t1 = rotating.get(i);
                Team t2 = rotating.get(rotating.size() - 1 - i - 1);
                matches.add(new Match(t1, t2)); 
            }

            rounds.add(new Round(roundNo, matches));

            Team last = rotating.remove(rotating.size() - 1);
            rotating.add(0, last);
        }

        return rounds;
    }

    /**
    * Validates the list of team names according to the business rules.
    * There must be at least two teams.
    * Names must not be {@code null} or blank.
    * Names must be unique in a case-insensitive comparison.
    * 
    * @param teamNames list of names to check
    * @throws InvalidInputException if the list has less than two items, contains blanks, or duplicates
    */
    private void validate(List<String> teamNames) throws InvalidInputException {
        if (teamNames == null || teamNames.size() < 2) {
            throw new InvalidInputException("At least 2 teams are required.");
        }
        HashSet<String> seen = new HashSet<>();
        for (String name : teamNames) {
            if (name == null || name.isBlank()) {
                throw new InvalidInputException("Team names must be non-empty.");
            }
            String key = name.trim().toLowerCase();
            if (!seen.add(key)) {
                throw new InvalidInputException(
                        "Team names must be unique (case-insensitive). Duplicated: " + name
                );
            }
        }
    }
}
