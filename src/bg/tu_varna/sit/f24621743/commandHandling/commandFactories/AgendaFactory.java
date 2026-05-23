package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.AgendaCommand;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
/**
 * Factory responsible for creating {@link AgendaCommand} instances.
 */
public class AgendaFactory implements CommandFactory {

    /**
     * Creates an {@link AgendaCommand} using given parameters.
     *
     * @param parameters arguments that are needed execute {@link AgendaCommand}:
     *                   <ul>
     *                       <li>[0] date </li>
     *                   </ul>
     *
     * @return {@link AgendaCommand} instance.
     *
     * @throws CommandParsingException if the parameter count is incorrect
     * or the date/time format is invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {

        Calendar calendar = ActiveCalendar.getActiveCalendar();
        DateTimeFormatter datePattern = Event.getDatePattern();


        if(calendar.getFile() == null){
            throw new FileNotOpenException("File not open");
        }

        if (parameters.length != 1) {
            throw new CommandParsingException("ERROR: Command book requires 1 parameter");
        }

        try{
            LocalDate date = LocalDate.parse(parameters[0], datePattern);
            return new AgendaCommand(date, calendar);

        }
        catch(DateTimeParseException e){
            throw new CommandParsingException("ERROR: Command agenda requires a valid date format");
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
        return ">agenda <date>  - returns a chronological list of all events for the day";
    }
}
