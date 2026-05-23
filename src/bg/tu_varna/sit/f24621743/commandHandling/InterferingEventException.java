package bg.tu_varna.sit.f24621743.commandHandling;

import bg.tu_varna.sit.f24621743.calendar.Event;

/**
 * Exception thrown when an {@link Event} is attempted to be added to the active calendar, but
 * it would create a conflict with already existing events.
 */
public class InterferingEventException extends RuntimeException {
    /**
     * Constructs a new InterferingEventException with given message.
     *
     * @param message the message to display on the screen.
     */
    public InterferingEventException(String message) {
        super(message);
    }
}
