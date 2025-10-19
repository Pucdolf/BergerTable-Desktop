/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pl.polsl.hetnal.main;
import pl.polsl.hetnal.model.BergerTableGenerator;
import pl.polsl.hetnal.view.View;
import pl.polsl.hetnal.view.ConsoleView;
import pl.polsl.hetnal.controller.AppController;
/**
 * Application entry point for the Berger table generator (console version).
 * 
 * Command-line parametes order: 
 * args[0] -> N (integer >= 2) - number of teams
 * args[1] -> team #1 name
 * args[2] -> team #2 name
 * args[3] -> team #3 name
 * ...
 * args[N] -> team #N name
 * 
 * Examples:
 * 4 A B C D
 * 3 "Team One" "Team Two" "Team Three"
 * 
 * If parameters are missing or invalid, the application falls back to interactive
 * input via the console and asks for N and the team names.
 * 
 * @author Jakub Hetnal
 * @version 1.0
 */
public class Berger_Hetnal {

    /**
     * Starts the application.
     * 
     * @param args CLI arguments as described in the class-level Javadoc
     */
    public static void main(String[] args) {
        BergerTableGenerator model = new BergerTableGenerator();
        View view = new ConsoleView();
        AppController controller = new AppController(model, view);
        controller.run(args);
    }
}
