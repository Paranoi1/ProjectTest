package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.HolidayCommand;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Factory responsible for validation data and creating {@link HolidayCommand} instances.
 */
public class HolidayFactory implements CommandFactory{


    /**
     * Creates an {@link HolidayCommand} using given parameters.
     *<p>
     *     Checks if a given date is valid.
     *</p>
     * @param parameters arguments that are needed execute {@link HolidayCommand}:
     *                   <ul>
     *                       <li>[0] date </li>
     *                   </ul>
     *
     * @return {@link HolidayCommand} instance.
     *
     * @throws CommandParsingException if the parameter count is incorrect
     * or the date format is invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar calendar = ActiveCalendar.getActiveCalendar();
        DateTimeFormatter datePattern = Event.getDatePattern();

        if(parameters.length != 1){
            throw new CommandParsingException("ERROR: Command holiday requires 1 parameter");
        }
        try{
            LocalDate date = LocalDate.parse(parameters[0], datePattern);
            return new HolidayCommand(date, calendar);
        }
        catch(DateTimeParseException e){
            throw new CommandParsingException("ERROR: Command holiday requires a valid date format");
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
        return ">holiday <date> - changes date to a holiday";
    }
}
