package bg.tu_varna.sit.f24621743.commandHandling;

/**
 * Defines a way to work with operations that require additional user input to work.
 */
public interface Menu {
    /**
     * Configures program to work in a way that the operation requires.
     * @param args additional parameters that might be needed for the execution.
     */
    void start(String[] args);

    /**
     * Responsible for getting the user input and setting up chain of execution.
     * @throws CommandParsingException
     */
    String handleInput() throws CommandParsingException;

    /**
     * Responsible for exiting the subprogram.
     */
    void exit();
}
