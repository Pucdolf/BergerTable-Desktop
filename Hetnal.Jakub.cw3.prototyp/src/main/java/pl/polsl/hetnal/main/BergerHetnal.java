package pl.polsl.hetnal.main;
import javax.swing.SwingUtilities;
import lombok.extern.java.Log;
import pl.polsl.hetnal.model.BergerTableGenerator;
import pl.polsl.hetnal.view.View;
import pl.polsl.hetnal.view.ConsoleView;
import pl.polsl.hetnal.controller.AppController;
import pl.polsl.hetnal.model.ScheduleGenerator;
import pl.polsl.hetnal.view.GraphicalView;
/**
 * Application entry point for the Berger table generator (console version).
 *
 * @author Jakub Hetnal
 * @version 3.0
 */
public class BergerHetnal {

    /**
    * Starts the application.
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
    * @param args CLI arguments as described in the class-level Javadoc
    */
    public static void main(String[] args) {
       
        SwingUtilities.invokeLater(() -> {
            ScheduleGenerator model = new BergerTableGenerator();
            //View view = new ConsoleView();
            View view = new GraphicalView();

            Thread controllerThread = new Thread(() -> {
            AppController controller = new AppController(model, view);
            controller.run(args);
            }, "ControllerThread");

            controllerThread.start();
        });
    }
}
