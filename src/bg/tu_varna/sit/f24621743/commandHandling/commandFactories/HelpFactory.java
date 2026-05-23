package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;

/**
 * Factory responsible for creating {@link HelpCommand} instances.
 */
public class HelpFactory implements CommandFactory{

    /**
     * Creates a command that displays all the command descriptions in the application
     *
     * @param parameters command parameters are ignored for this command.
     * @return an {@link HelpCommand} instance.
     */
    @Override
    public CLICommand create(String[] parameters) {
        return new HelpCommand();
    }

    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">help - shows the description of all of the commands";
    }
}
