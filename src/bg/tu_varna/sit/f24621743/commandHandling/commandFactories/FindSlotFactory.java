package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindSlotCommand;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Factory responsible for creating {@link FindSlotCommand} instances.
 * <p>
 * It validates user input and parses it into {@link FindCommand}
 */
public class FindSlotFactory implements CommandFactory{

    /**
     * Parses and validates the parameters then creates a {@link FindSlotCommand} instance.
     *
     * @param parameters arguments that are needed for the operation:
     *                   <ul>
     *                       <li>[0] date from</li>
     *                       <li>[1] slot duration</li>
     *                   </ul>
     *
     * @return {@link FindSlotCommand} instance.
     *
     * @throws CommandParsingException if the number of parameters is invalid or any of the parameters cannot be parsed.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar calendar = ActiveCalendar.getActiveCalendar();
        DateTimeFormatter datePattern = Event.getDatePattern();


        if (parameters.length != 2) {
            throw new CommandParsingException("ERROR: Command 'findSlot' requires 2 parameters");
        }

        try{
            LocalDate dateFrom = LocalDate.parse(parameters[0], datePattern);
            int hours = Integer.parseInt(parameters[1]);
            if (hours <= 0 || hours >= 24) {
                throw new CommandParsingException("ERROR: Hours must be between 1 and 24");
            }
            return new FindSlotCommand(dateFrom, hours, calendar);
        }
        catch(DateTimeParseException | NumberFormatException e){
            throw new CommandParsingException("ERROR: Invalid date or integer format");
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
    return  ">findSlot <fromDate> <hours> - finds an available date for an event spanning given amount of hours";
    }
}
