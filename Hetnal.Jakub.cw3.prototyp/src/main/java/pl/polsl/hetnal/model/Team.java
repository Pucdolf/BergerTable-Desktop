package pl.polsl.hetnal.model;

/**
 * Represents single immutable team entity used in the schedule.
 * Validation lives in the compact constructor.
 * 
 * @param id unique team identifier (must be -1 for BYE or non-negative)
 * @param name team name (non-null, non-empty)
 * 
 * @author Jakub Hetnal
 * @version 2.0
 */
public record Team(int id, String name) {

    /** Special team representing a bye round. */
    public static final Team BYE = new Team(-1, "BYE");

    /**
     * Validates team id and name
     * 
     * @throws IllegalArgumentException if id is less than -1, or if name is null or blank
     */
    public Team {
        if (id < -1) {
            throw new IllegalArgumentException("Team id must be >= -1");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Team name must be non-empty");
        }
    }

    /**
     * Indicates whether this team represents a bye.
     * 
     * @return true if this is the #BYE team
     */
    public boolean isBye() {
        return id == -1;
    }
}
