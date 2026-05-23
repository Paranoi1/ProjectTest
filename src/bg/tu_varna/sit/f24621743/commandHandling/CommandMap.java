package bg.tu_varna.sit.f24621743.commandHandling;

import bg.tu_varna.sit.f24621743.commandHandling.commandFactories.CommandFactory;

import java.util.Map;

/**
 * Defines a map with command names
 * tied their corresponding {@link CommandFactory} instances.
 */

public interface CommandMap {
    /**
     * Returns the {@link CommandFactory} tied
     * to the given command name.
     *
     * @param commandName the name of the command.
     * @return the corresponding command factory.
     *
     * @throws CommandParsingException if no command exists for the given name.
     */
    CommandFactory getCommand(String commandName) throws CommandParsingException;

    /**
     * Returns the instance of the command map
     *
     * @return a map containing all registered commands
     */
    Map<String, CommandFactory> getCommandmap();
}
