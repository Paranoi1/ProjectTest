package bg.tu_varna.sit.f24621743.commandHandling;


/**
 * Exception thrown when a command fails during its creation.
 *
 * <p>
 *      This exception occurs during the parsing of the commands, due to faulty parameters.
 * </p>
 */
public class CommandParsingException extends RuntimeException {
    /**
     * Constructs a new CommandParsingException with given message.
     *
     * @param message the message to display on the screen.
     */
    public CommandParsingException(String message) {
        super(message);
    }
}
