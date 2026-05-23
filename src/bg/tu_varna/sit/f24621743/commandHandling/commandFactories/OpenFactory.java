package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.OpenCommand;

/**
 * Factory responsible for validation data and creating {@link OpenCommand} instances.
 */
public class OpenFactory implements CommandFactory{

    /**
     * Creates an {@link OpenCommand} using given parameters.
     * @param parameters arguments that are needed execute {@link OpenCommand}:
     *            <ul>
     *                <li>[0] location of the calendar to open </li>
     *            </ul>
     *
     * @return {@link OpenCommand} instance.
     *
     * @throws CommandParsingException if the parameter count is incorrect
     * or the date format is invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {

        if(parameters.length != 1){
            throw new CommandParsingException("ERROR: Command merge requires 1 parameter");
        }

        String filePath = parameters[0];
        return new OpenCommand(filePath);
    }


    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">open <file> - opens a file at a given file path";
    }
}
