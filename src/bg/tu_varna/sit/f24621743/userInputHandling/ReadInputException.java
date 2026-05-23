package bg.tu_varna.sit.f24621743.userInputHandling;

import bg.tu_varna.sit.f24621743.calendar.Event;

/**
 * Exception thrown when user input is empty.
 */
public class ReadInputException extends RuntimeException {
    /**
     * Constructs a new ReadInputException with given message.
     *
     * @param message the message to display on the screen.
     */
    public ReadInputException(String message) {
        super(message);
    }
}
