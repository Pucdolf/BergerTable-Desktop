package pl.polsl.hetnal.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import lombok.*;

/**
 * Console-based implementation of the View interface.
 * 
 * Responsible for interacting with the user via standard input and output streams.
 * It provides methods for displaying messages, errors, asking for data, and printing
 * the final Berger table schedule.
 * 
 * All input is handled using Scanner reading from System.in.
 * 
 * @author Jakub Hetnal
 * @version 2.0
 */
@Getter
@Setter
public class ConsoleView implements View {

    /** Scanner used to read input from the console. */
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Displays an initial greeting message to the user.
     *
     */
    @Override
    public void helloMessage(){
        System.out.println("""
                            ================ Welcome to Berger Table Generator ================ 
                                               Please click ENTER to begin
                            ===================================================================
                            """);
        scanner.nextLine();
    }
    
    /**
     * Displays a normal message on the standard output.
     * 
     * @param message text to display
     */
    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }
    
    
    /**
     * Displays an error message on the standard error output.
     * 
     * @param error description of the error
     */
    @Override
    public void showError(String error) {
        System.err.println("[ERROR] " + error);
    }

    /**
     * Asks the user to enter the number of teams participating in the tournament.
     * 
     * The method continues prompting until a valid integer greater or equal to 2 is provided.
     * 
     * @return number of teams (integer >= 2)
     */
    @Override 
    public int askTeamsCount() {
        while (true) {
            System.out.print("Enter number of teams (>=2): ");
            String line = scanner.nextLine();
            try {
                int n = Integer.parseInt(line.trim());
                if (n >= 2) return n;
                showError("Number must be >= 2.");
            } catch (NumberFormatException ex) {
                showError("Please enter a valid integer.");
            }
        }
    }

    /**
     * Asks the user to enter names for each team.
     * 
     * The method validates that names are not empty or whitespace-only.
     * 
     * @param n number of teams to input.
     * @return list of team names entered by the user
     */
    @Override  
    public List<String> askTeamNames(int n) {
        List<String> names = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            while (true) {
                System.out.print("Enter team " + i + " name: ");
                String name = scanner.nextLine().trim();
                if (!name.isBlank()) {
                    names.add(name);
                    break;
                } else {
                    showError("Name cannot be empty.");
                }
            }
        }
        return names;
    }

    /**
     * Prints the generated Berger schedule to the console.
     * 
     * Each round is displayed as a header followed by a list of matches.
     * 
     * @param schedule list of rounds, where each round is a list of match strings (e.g., "A - B")
     */
    @Override 
    public void printSchedule(List<List<String>> schedule) {
    int roundNo = 1;
    for (List<String> round : schedule) {
        System.out.println("\n====== Round " + roundNo++ + " ======");
        for (String match : round) {
            System.out.println("MATCH " + match);
        }
    }
}

}
