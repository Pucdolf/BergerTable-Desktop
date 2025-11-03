package pl.polsl.hetnal.model;

/**
 * Single pairing in a round. If one of teams is Team.BYE,
 * that team pauses in this round.
 */
public record Match(Team home, Team away) {

    public Match {
        if (home == null || away == null) {
            throw new IllegalArgumentException("Teams cannot be null");
        }
    }

    /** Returns true when this pairing effectively is a BYE for one team. */
    public boolean involvesBye() {
        return home.isBye() || away.isBye();
    }

    /** Human-friendly label, keeping existing "A - B" shape used by views. */
    public String label() {
        return home.name() + " - " + away.name();
    }
}
