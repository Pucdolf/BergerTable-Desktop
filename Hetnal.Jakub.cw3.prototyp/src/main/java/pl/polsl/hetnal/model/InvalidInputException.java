package pl.polsl.hetnal.model;

import lombok.experimental.StandardException;
/**
 * Custom checked exception thrown when the model detects invalid input
 * (e.g., less than two teams, empty names, or duplicated names).
 * 
 * @author Jakub Hetnal
 * @version 2.0
 */
@StandardException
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
