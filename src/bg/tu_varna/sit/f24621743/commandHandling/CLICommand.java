package bg.tu_varna.sit.f24621743.commandHandling;


/**
 * Defines a command that can be invoked inside the program.
 */
public interface CLICommand {
    /**
     * Method that invokes an actual functionality of the command.
     **
     * @throws CommandExecutionException if something went wrong during the execution (ex. trying to book an overlapping event).
     * @return Message that the command has to return.
     */
    String action() throws CommandExecutionException;
}
