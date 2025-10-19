/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.model;

/**
 * Custom checked exception thrown when the model detects invalid input
 * (e.g., less than two teams, empty names, or duplicated names).
 * 
 * @author Jakub Hetnal
 * @version 1.0
 */
public class InvalidInputException extends Exception {

    /**
     * Exception constructor that creates InvalidInputException with a detailed message.
     * 
     * @param message the detail message.
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
