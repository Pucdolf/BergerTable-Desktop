package pl.polsl.hetnal.model;

import java.util.List;

/**
 * Common interface for all schedule generator algorithms.
 * Defines a single method for generating a match schedule.
 * 
 * @author Jakub Hetnal
 * @version 2.0
 */
@FunctionalInterface
public interface ScheduleGenerator {

    /**
     * Generates a round-robin or other type of tournament schedule.
     * 
     * @param teamNames list of team names
     * @return a list of rounds, each round containing a list of matches ("A - B")
     * @throws InvalidInputException if input data is invalid
     */
    public List<List<String>> generate(List<String> teamNames) throws InvalidInputException;
    
}
