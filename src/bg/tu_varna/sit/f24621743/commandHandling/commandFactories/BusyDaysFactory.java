package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.BusyDaysCommand;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Factory responsible for creating {@link BusyDaysCommand} instances.
 * This factory parses user input parameters and validates them.
 *
 */
public class BusyDaysFactory implements CommandFactory{

    /**
     * Creates a {@link BusyDaysCommand} instance.
     *
     * @param parameters arguments that are needed for the operation:
     *                   <ul>
     *                       <li>[0] to date</li>
     *                       <li>[1] from date</li>
     *                   </ul>
     *
     * @return {@link BusyDaysCommand} instance.
     *
     * @throws CommandParsingException if parameters are invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar calendar = ActiveCalendar.getActiveCalendar();
        DateTimeFormatter datePattern = Event.getDatePattern();

        if(parameters.length != 2){
            throw new CommandParsingException("ERROR: Command find requires 2 parameter");
        }

        try{
            LocalDate toDate = LocalDate.parse(parameters[0], datePattern);
            LocalDate fromDate = LocalDate.parse(parameters[1], datePattern);

            if (toDate.isAfter(fromDate) || toDate.isEqual(fromDate)) {
                throw new CommandParsingException("ERROR: toDate must be before fromDate");
            }

            return new BusyDaysCommand(toDate, fromDate, calendar);

        }
        catch(DateTimeParseException e){
            throw new CommandParsingException("ERROR: Command find requires a valid date format");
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
        return ">busyDays <fromDate> <toDate> - displays a workload statistic";
    }

}
