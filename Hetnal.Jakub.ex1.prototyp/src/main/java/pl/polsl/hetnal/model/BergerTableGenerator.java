/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/**
 * Generates a single round-robin (Berger) schedule using the classic "circle method".
 * If the number of teams is odd, a BYE placeholder is inserted and BYE-pairs are 
 * also displayed in output (the team having BYE skips that round).
 
 * @author Jakub Hetnal
 * @version 1.0
 */
public class BergerTableGenerator {

    /** Placeholder name used when the number of teams is odd. */
    private static final String BYE = "(BYE)";
    
    /**
     * Validates input and generates the Berger shcedule.
     * 
     * @param teamNames list of team names
     * @return a list of rounds; each round is a list of match strings
     * @throws InvalidInputException if validation fails (too few teams, empty or duplicated names)
     */
    public List<List<String>> generate(List<String> teamNames) throws InvalidInputException {
        validate(teamNames);

    
        List<Team> teams = new ArrayList<>();
        for (int i = 0; i < teamNames.size(); i++) {
            teams.add(new Team(i, teamNames.get(i)));
        }

       
        boolean hadOdd = false;
        if (teams.size() % 2 != 0) {
            teams.add(new Team(teams.size(), BYE));
            hadOdd = true;
        }

        int n = teams.size();
        int rounds = n - 1; // Berger
        int half = n / 2;

       
        List<Team> rotating = new ArrayList<>(teams);
        Team fixed = rotating.remove(0);

        List<List<String>> schedule = new ArrayList<>();

        for (int r = 0; r < rounds; r++) {
            List<String> round = new ArrayList<>(half);

          
            List<Team> left = new ArrayList<>();
            List<Team> right = new ArrayList<>();

            left.add(fixed);
            left.addAll(rotating.subList(0, half - 1));
            right.addAll(rotating.subList(half - 1, rotating.size()));
            Collections.reverse(right);

            for (int i = 0; i < half; i++) {
                Team a = left.get(i);
                Team b = right.get(i);

                round.add(a.getName() + " - " + b.getName());
                
            }

            schedule.add(round);

           
            Team last = rotating.remove(rotating.size() - 1);
            rotating.add(0, last);
        }

        return schedule;
    }

    /**
     * Validates the list of team names according to the business rules.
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
                throw new InvalidInputException("Team names must be unique (case-insensitive). Duplicated: " + name);
            }
        }
    }
}
