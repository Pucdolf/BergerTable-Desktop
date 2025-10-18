/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.view;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author jakub
 */
public class ConsoleView {
    
    private final Scanner scanner = new Scanner(System.in);
    
    public void helloMessage(String message){
        System.out.println(message);
        scanner.nextLine();
    }
    
    public void showMessage(String message){
        System.out.println(message);
    }
    
    public void showError(String error){
        System.out.println("[ERROR] " + error);
    }
    
    public int askTeamCount(){
        while(true){
            System.out.print("Enter number of teams (>=2): ");
            String line = scanner.nextLine();
            
            try{
                int n = Integer.parseInt(line.trim());
                if(n >= 2) return n;
                showError("Number must be >= 2.");
            }
            catch(NumberFormatException ex){
                showError("Please enter a valid integer.");
            }
            
        }
    }
    
    public List<String> askTeamNames(int n){
        List<String> teamNames = new ArrayList<>(n);
        for(int i = 1; i <= n; i++){
            while(true){
                System.out.print("Enter team " + i + " name: ");
                String name = scanner.nextLine().trim();
                if(!name.isBlank()){
                    teamNames.add(name);
                    break;
                } 
                else{
                    showError("Name cannot be empty.");
                }
           }
        }
        return teamNames;
    }
    
    public void printSchedule(List<List<String>> schedule){
        
        for(int roundIndex = 0; roundIndex <= schedule.size(); roundIndex++){
            System.out.println("\n====== Round " + (roundIndex + 1) + " ======");
            for(String match : schedule.get(roundIndex)){
                System.out.println("MATCH " + match);
            }
        }
    }
    
    
}
