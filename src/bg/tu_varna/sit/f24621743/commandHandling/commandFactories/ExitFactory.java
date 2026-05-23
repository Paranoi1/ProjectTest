package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.ExitCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;

/**
 * This factory handles the {@code exit} command, which terminates
 * the application execution. The exit command does not require any parameters.
 */
public class ExitFactory implements CommandFactory{

    /**
     * Creates a command that exits the application
     *
     * @param parameters command parameters ignored for this command.
     * @return an {@link ExitCommand} instance.
     */
    @Override
    public CLICommand create(String[] parameters) {
        return new ExitCommand();
    }

    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">exit - exists the program";
    }
}
