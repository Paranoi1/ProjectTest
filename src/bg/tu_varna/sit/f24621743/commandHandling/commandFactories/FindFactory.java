package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindCommand;

/**
 * Factory responsible for creating {@link FindCommand} instances.
 * <p>
 * This parses user input into {@link FindCommand}
 */
public class FindFactory implements CommandFactory{

    /**
     * Parses and validates the parameters then creates a {@link FindCommand} instance.
     *
     * @param parameters arguments that are needed for the operation:
     *                   <ul>
     *                       <li>[0] target value to find</li>
     *                   </ul>
     *
     * @return {@link FindCommand} instance.
     *
     * @throws CommandParsingException if the number of parameters is invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar calendar = ActiveCalendar.getActiveCalendar();

        if(parameters.length != 1){
            throw new CommandParsingException("ERROR: Command find requires 1 parameter");
        }
        String target = parameters[0];
        return new FindCommand(target, calendar);
    }
    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">find <string> - returns all events with a given string in the name or the note";
    }
}
