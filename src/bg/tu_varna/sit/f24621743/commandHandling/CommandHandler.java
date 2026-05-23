package bg.tu_varna.sit.f24621743.commandHandling;

import bg.tu_varna.sit.f24621743.commandHandling.commandFactories.CommandFactory;

/**
 * Handler that executes operations.
 * <p>
 * It uses a {@link CommandMap} to parse operation names
 * into {@link CommandFactory} instances which then create executable {@link CLICommand} objects.
 */

public class CommandHandler {
    /**
     * Singleton instance of CommandHandler.
     */
    private static CommandHandler instance;
    /**
     * Mapping between command names and their factories.
     */
    private static CommandMap commandMap;

    /**
     * Returns the singleton instance of {@code CommandHandler}.
     *
     * @return shared CommandHandler instance
     */
    public static CommandHandler getInstance() {
        if (instance == null){
            instance = new CommandHandler();
        }
        return instance;
    }

    /**
     * Sets the command map used to parse commands.
     *
     * @param commandMap the command map containing available commands
     */
    public void setCommandMap(CommandMap commandMap) {
        CommandHandler.commandMap = commandMap;
    }

    /**
     * Executes a command based on the provided command name and parameters.
     *
     * @param commandPrompt the name of the command.
     * @param parameters the arguments for the command.
     *
     * @throws CommandParsingException if the command is not found in the map.
     * @return the String result of the command after execution.
     */
    public String executeCommand(String commandPrompt, String[] parameters) throws CommandParsingException {
           CLICommand command = commandMap.getCommand(commandPrompt).create(parameters);
           return command.action();
    }

}
