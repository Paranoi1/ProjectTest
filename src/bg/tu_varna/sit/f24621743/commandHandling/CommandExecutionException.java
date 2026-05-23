package bg.tu_varna.sit.f24621743.commandHandling;

/**
 * Exception thrown when a command fails during execution.
 *
 * <p>
 *      This exception occurs during the execution of a command, after a command has been successfully parsed.
 * </p>
 */
public class CommandExecutionException extends RuntimeException {
    /**
     * Constructs a new CommandExecutionException with given message.
     *
     * @param message the message to display on the screen.
     */
    public CommandExecutionException(String message) {
        super(message);
    }
}
