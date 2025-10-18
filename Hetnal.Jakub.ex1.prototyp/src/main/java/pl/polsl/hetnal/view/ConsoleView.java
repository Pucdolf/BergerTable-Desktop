/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.view;

import java.util.Scanner;
/**
 *
 * @author jakub
 */
public class ConsoleView {
    
    private final Scanner scanner = new Scanner(System.in);
    
    public String askForName(){
        System.out.println("Podaj swoje imie: ");
        return scanner.nextLine();
    }
    
    public void showMessage(String message) {
        System.out.println(message);
    }
}
