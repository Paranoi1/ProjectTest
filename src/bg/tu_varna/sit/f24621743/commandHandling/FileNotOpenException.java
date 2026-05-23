package bg.tu_varna.sit.f24621743.commandHandling;


/**
 * Exception thrown when a command attempts to be executed when there's no active calendar.
*/
public class FileNotOpenException extends RuntimeException {

    /**
     * Constructs a new FileNotOpenException with given message.
     *
     * @param message the message to display on the screen.
     */
    public FileNotOpenException(String message) {
        super(message);
    }
}
