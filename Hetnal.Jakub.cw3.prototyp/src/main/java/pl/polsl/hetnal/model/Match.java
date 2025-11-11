package pl.polsl.hetnal.model;

/**
 * Single pairing in a round. If one of teams is Team.BYE,
 * that team pauses in this round.
 */
public record Match(Team home, Team away, MatchType type) {
    
    public Match(Team home, Team away){
        this(home, away, 
                (home != null && away != null && (home.isBye() || away.isBye()))
                ? MatchType.BYE
                : MatchType.REGULAR);
    }
    
    public Match {
        if (home == null || away == null) {
            throw new IllegalArgumentException("Teams cannot be null");
        }
        if(type == null){
            throw new IllegalArgumentException("MatchType cannot be null");
        }
    }

    /** Returns true when this pairing effectively is a BYE for one team. */
    public boolean involvesBye() {
        return type == MatchType.BYE;
    }

    /** Human-friendly label, keeping existing "A - B" shape used by views. */
    public String label() {
        if(type == MatchType.BYE){
            if(home.isBye() && !away.isBye()){
                return away.name() + " - (BYE)";
            }else if(!home.isBye() && away.isBye()) {
                return home.name() + " - (BYE)";
            } else{
                return "(BYE)";
            }
        }
        return home.name() + " - " + away.name();
    }
}
