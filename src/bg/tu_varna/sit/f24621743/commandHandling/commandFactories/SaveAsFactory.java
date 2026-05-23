package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.OpenCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.SaveCommand;

import java.io.File;

public class SaveAsFactory implements CommandFactory{

    /**
     * Creates a {@link SaveAsFactory} using given parameters.
     * @param parameters arguments that are needed execute {@link OpenCommand}:
     *            <ul>
     *                <li>[0] location of the calendar to open </li>
     *            </ul>
     *
     * @return {@link OpenCommand} instance.
     *
     * @throws CommandParsingException if the parameter count is incorrect
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {

        if(parameters.length != 1){
            throw new CommandParsingException("ERROR: filepath is invalid");
        }

        String filePath = parameters[0];
        File file = new File(filePath);
        return new SaveCommand(file);

    }
    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">saveAs <file> - saves all the changes into a given file path";
    }
}