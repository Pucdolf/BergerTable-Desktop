package pl.polsl.hetnal.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;


public class BergerTableGenerator implements ScheduleGenerator {

    @Override
    public List<List<String>> generate(List<String> teamNames) throws InvalidInputException {
        var rounds = generateStructured(teamNames);                
        
        List<List<String>> legacy = new ArrayList<>(rounds.size());
        for (Round r : rounds) {
            List<String> row = new ArrayList<>(r.matches().size());
            for (Match m : r.matches()) {
                row.add(m.label());
            }
            legacy.add(row);
        }
        return legacy;
    }

    /**
     * New structured output using records.
     */
    public List<Round> generateStructured(List<String> teamNames) throws InvalidInputException {
        validate(teamNames);

        // Build teams (0..n-1)
        List<Team> teams = new ArrayList<>(teamNames.size());
        for (int i = 0; i < teamNames.size(); i++) {
            teams.add(new Team(i, teamNames.get(i).trim()));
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

        
            Team a, b;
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
