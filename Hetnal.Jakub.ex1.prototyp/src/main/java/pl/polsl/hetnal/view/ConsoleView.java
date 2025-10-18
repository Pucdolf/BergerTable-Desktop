/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.view;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ConsoleView implements View {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void helloMessage(String message){
        System.out.println(message);
        scanner.nextLine();
    }
    
    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showError(String error) {
        System.err.println("[ERROR] " + error);
    }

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

    @Override 
    public void printSchedule(List<List<String>> schedule) {
    for (int r = 0; r < schedule.size(); r++) {
        System.out.println("\n====== Round " + (r + 1) + " ======");
        for (String m : schedule.get(r)) {
            System.out.println("MATCH " + m);
        }
    }
}

}
