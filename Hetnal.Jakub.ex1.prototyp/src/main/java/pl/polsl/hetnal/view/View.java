/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pl.polsl.hetnal.view;

import java.util.List;

/**
 * View abstraction for user interaction.
 * Implementations should keep I/O concers separate from business logic.
 * 
 * @author Jakub Hetnal
 * @version 1.0
 */
public interface View {
     

    /**
     * Prints an initial hello message.
     * 
     * @param message Text to show
     */
    public void helloMessage(String message);
    
    
    /**
     * Prints a normal message to the user.
     * 
     * @param message Text to show
     */
    public void showMessage(String message);
  
    /**
     * Prints an error message to the user
     * 
     * @param error Error description
     */
    public void showError(String error);
 
    /**
     * Asks the aser for the number of teams (n)
     * 
     * @return n Number of team names
     */
    public int askTeamsCount();
  
    /**
     * Ask the user to provide team names, one per line.
     * 
     * @param n Number of teams
     * @return List of team names
     */
    public List<String> askTeamNames(int n);

    /**
     * Renders the generated schedule in a readable format.
     * 
     * @param schedule List of rounds; each round is a list of "A - B" pairs
     */
    public void printSchedule(List<List<String>> schedule);
}
