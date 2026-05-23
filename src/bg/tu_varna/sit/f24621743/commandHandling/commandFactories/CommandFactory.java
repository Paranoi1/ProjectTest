package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.CommandHandler;

/**
 * creates an instance of {@link CLICommand} that will be executed in {@link CommandHandler}.
 * <p>
 * Implementations of the interface are responsible for parsing and validating the provided parameters into {@link CLICommand}
 */
public interface CommandFactory {
    /**
     * Creates a {@link CLICommand} based on the provided parameters.
     * Parses and validates those parameters into {@link CLICommand}.
     *
     * @param parameters the raw input parameters for the command.
     * @return command that will be executed.
     *
     * @throws CommandParsingException if the parameters are invalid or cannot be parsed into a command.
     */
    CLICommand create(String[] parameters) throws CommandParsingException;
}
