package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.CloseCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;

/**
 * Factory responsible for creating {@link CloseCommand} instances.
 */
public class CloseFactory implements CommandFactory{

    /**
     * Checks if there are a calendar to close, then returns a {@link CloseCommand} instance.
     *
     * @param parameters arguments that are needed for the operation:
     *                   <ul>
     *                       <li>[0] calendar</li>
     *                   </ul>
     *
     * @return {@link CloseCommand} instance.
     *
     * @throws CommandParsingException if a there's no active calendar.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        try{
            Calendar calendar = ActiveCalendar.getActiveCalendar();
            return new CloseCommand(calendar);

        }catch(FileNotOpenException e){
            throw new CommandParsingException(e.getMessage());
        }
    }

    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">close - closes currently opened file";
    }
}
