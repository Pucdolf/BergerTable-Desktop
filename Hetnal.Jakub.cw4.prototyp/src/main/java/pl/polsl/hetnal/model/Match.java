package pl.polsl.hetnal.model;

/**
 *Represents a single match (pairing) in a tournament round.
 * 
 * A match consists of two participating teams: home and away.
 * The MatchType value indicates whether the match is a regular match
 * or a BYE match (one team has no opponent and rests during this round).
 * 
 * BYE matches are created automatically when the number of teams in the
 * tournament is odd. In such cases, one of the Team objects is
 * 
 * Team#BYE, representing a free round.
 * 
 * @param home the first team participating in the match
 * @param away the second team participating in the match
 * @param type the type of the match MatchType#REGULAR or MatchType#BYE
 * 
 * @author Jakub Hetnal
 * @version 2.0
 */
public record Match(Team home, Team away, MatchType type) {
    
    /**
     * Convenience constructor that automatically determines the MatchType
     * based on whether one of the participating teams is Team#BYE.
     * 
     * @param home the first team
     * @param away the second team
     */
    public Match(Team home, Team away){
        this(home, away, 
                (home != null && away != null && (home.isBye() || away.isBye()))
                ? MatchType.BYE
                : MatchType.REGULAR);
    }
    
    /**
     * Canonical constructor with validation.
     * 
     * @param home the first team
     * @param away the second team
     * @param type IllegalArgumentException if home or away is null
     */
    public Match {
        if (home == null || away == null) {
            throw new IllegalArgumentException("Teams cannot be null");
        }
        if(type == null){
            throw new IllegalArgumentException("MatchType cannot be null");
        }
    }

    /**
     * Indicates whether this match is a BYE match.
     * A BYE match occurs when exactly one participant is Team#BYE.
     * 
     * @return true if the match involves a BYE team, otherwise false.
     */
    public boolean involvesBye() {
        return type == MatchType.BYE;
    }

    /**
     * Returns a human-friendly text label of the match.
     * Formatting rules:
     *   Regular match: "Home - Away"
     *   BYE match with only one real team: "TeamName - (BYE)"
     *   Two BYE teams (edge case): "(BYE)"
     * 
     * @return  formatted match label
     */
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
