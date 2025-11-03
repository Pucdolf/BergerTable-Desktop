package pl.polsl.hetnal.model;

/**
 * Immutable team entity used in the schedule.
 * Validation lives in the compact constructor.
 */
public record Team(int id, String name) {

    public static final Team BYE = new Team(-1, "BYE");

    public Team {
        if (id < -1) {
            throw new IllegalArgumentException("Team id must be >= -1");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Team name must be non-empty");
        }
    }

    /** Convenience flag for the special "bye" team. */
    public boolean isBye() {
        return id == -1;
    }
}
