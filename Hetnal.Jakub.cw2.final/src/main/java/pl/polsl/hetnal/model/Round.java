package pl.polsl.hetnal.model;

import java.util.List;

/** A numbered round with its matches. */
public record Round(int number, List<Match> matches) {
    public Round {
        if (number <= 0) {
            throw new IllegalArgumentException("Round number must be positive");
        }
        if (matches == null || matches.isEmpty()) {
            throw new IllegalArgumentException("Round must contain matches");
        }
    }
}
