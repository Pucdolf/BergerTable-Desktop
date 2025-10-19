/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.controller;
import pl.polsl.hetnal.model.BergerTableGenerator;
import pl.polsl.hetnal.model.InvalidInputException;
import pl.polsl.hetnal.view.View;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Controller layer that coordinates the flow between model and view.
 *
 * Responsibilities:
 * Parsing command-line arguments (number of teams and team names),
 * Handling invalid or missing arguments by switching to interface mode,
 * Delegating the schedule generation to the BergerTableGenerator model,
 * Displaying results or error messages using the View interface.
 * 
 * Expected CLI parameters: 
 * args[0] -> N (integer >= 2) - number of teams
 * args[1] -> team #1 name
 * args[2] -> team #2 name
 * ...
 * args[N] -> team #N name
 * 
 * If parameters are missing or invalid, the application switches to interctive mode
 * and requests input from the user through the console view.
 * 
 * @author Jakub Hetnal
 * @version 1.0
 */
public class AppController {

    /** Model responsible for generating Berger round-robin schedule. */
    private final BergerTableGenerator generator;
    
    /** View layer used for user interaction and output rendering. */
    private final View view;

    /**
     * Constructs a controller connecting the model and the view.
     * 
     * @param generator the BergerTableGenerator instance to generate schedules
     * @param view implementation to comunicate with the user
     */
    public AppController(BergerTableGenerator generator, View view) {
        this.generator = generator;
        this.view = view;
    }

    /**
     * Executes the main application logic.
     * 1. Attempts to read team data from CLI arguments.
     * 2. If arguments are missing or invalid, switches to interactive mode.
     * 3. Invokes the model to generate the Berger schedule.
     * 4. Displays results or error messages via the view.
     * 
     * @param args comand-line arguments passed from the main method
     */
    public void run(String[] args) {
        List<String> teamNames = null;
        
        view.helloMessage("""
                            ================ Welcome to Berger Table Generator ================ 
                                         Please click ENTER to begin
                            ===================================================================
                            """);
        
     
        if (args != null && args.length >= 3) {
         
            try {
                int n = Integer.parseInt(args[0]);
                if (n >= 2 && args.length == n + 1) {
                    teamNames = new ArrayList<>(Arrays.asList(args).subList(1, n + 1));
                } else {
                    view.showError("Invalid CLI: expected " + (n + 1) + " args, got " + args.length + ". Switching to interactive mode.");
                }
            } catch (NumberFormatException ex) {
                view.showError("First argument must be an integer (N). Switching to interactive mode.");
            }
        } else if (args != null && args.length > 0) {
            view.showError("Invalid CLI: not enough arguments. Switching to interactive mode.");
        }

        if (teamNames == null) {
            int n = view.askTeamsCount();
            teamNames = view.askTeamNames(n);
        }

        try {
            var schedule = generator.generate(teamNames);
            view.showMessage("\nBerger table for " + teamNames.size() + " teams:");
            view.printSchedule(schedule);
        } catch (InvalidInputException ex) {
            view.showError("Cannot generate schedule: " + ex.getMessage());
        }
    }
}
