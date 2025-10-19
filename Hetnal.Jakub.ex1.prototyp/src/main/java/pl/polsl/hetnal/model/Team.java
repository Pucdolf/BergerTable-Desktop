/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.model;


/**
 * Represents a single team participating in the round-robin tournament.
 * 
 * @author Jakub Henal
 * @version 1.0
 */
public class Team {
    
    /** Unique numeric identifier of the team (>=0). */
    private final int id;
    
    /** Display name of the team (non-empty). */
    private String name;

    /**
     * Constructs a team.
     * 
     * @param id unique numeric id (>=0)
     * @param name non-empty team name
     */
    public Team(int id, String name) {
        this.id = id;
        this.name = name;
    }

   /**
    * Returns the unique id of the team.
    * 
    * @return team id
    */
    public int getId() {
        return id;
    }

    /**
    * Returns the name of the team.
    * 
    * @return team name
    */
    public String getName() {
        return name;
    }

   
    /**
     * Updates the team name.
     * 
     * @param name new non-empty name
     */
    public void setName(String name) {
        this.name = name;
    }
}
