/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.controller;
import pl.polsl.hetnal.model.BergerTableGenerator;
import pl.polsl.hetnal.model.InvalidInputException;
import pl.polsl.hetnal.view.ConsoleView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AppController {

    private final BergerTableGenerator generator;
    private final ConsoleView view;

  
    public AppController(BergerTableGenerator generator, ConsoleView view) {
        this.generator = generator;
        this.view = view;
    }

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
