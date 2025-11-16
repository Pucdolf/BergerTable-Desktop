package pl.polsl.hetnal.model;

import java.util.List;

/** 
 * Represents a single tournament round containing its number and list of matches
 * 
 * @param number sequential round number (must be >0)
 * @param matches list of matches in this round (non-null, non-empty)
 * 
 * @author Jakub Hetnal
 * @version 1.0
 */
public record Round(int number, List<Match> matches) {
    
    /**
     * Validates round number and match list.
     * 
     * @throws IllegalArgumentException if number is less than or equal to zero,
     * or matches is null/empty
     */
    public Round {
        if (number <= 0) {
            throw new IllegalArgumentException("Round number must be positive");
        }
        if (matches == null || matches.isEmpty()) {
            throw new IllegalArgumentException("Round must contain matches");
        }
    }
}
