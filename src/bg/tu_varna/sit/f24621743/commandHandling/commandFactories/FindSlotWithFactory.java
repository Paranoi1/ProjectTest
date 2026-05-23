package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.CalendarManager;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindSlotWithCommand;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.FileOpening;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Factory responsible for creating {@link FindSlotWithCommand} instances.
 * <p>
 * It validates user input and parses it into {@link FindSlotWithCommand}
 */

public class FindSlotWithFactory implements CommandFactory{

    /**
     * Parses and validates the parameters then creates a {@link FindSlotWithCommand} instance.
     *
     * @param parameters arguments that are needed for the operation:
     *                   <ul>
     *                       <li>[0] date from</li>
     *                       <li>[1] slot duration</li>
     *                       <li>[2] location of the file to synchronize the search with</li>
     *                   </ul>
     *
     * @return {@link FindSlotWithCommand} instance.
     *
     * @throws CommandParsingException if the number of parameters is invalid or any of the parameters cannot be parsed.
     * As well as if the given calendar doesn't exist in the {@link CalendarManager}.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar currentCalendar = ActiveCalendar.getActiveCalendar();
        DateTimeFormatter datePattern = Event.getDatePattern();
        FileOpening fo = new FileOpening();


        if (parameters.length != 3) {
            throw new CommandParsingException("ERROR: Command 'findSlotWith' requires 3 parameters");
        }

        try{
            LocalDate dateFrom = LocalDate.parse(parameters[0], datePattern);
            int hours = Integer.parseInt(parameters[1]);
            String fileLocation = parameters[2];

            if (hours <= 0 || hours >= 24) {
                throw new CommandParsingException("ERROR: Hours must be between 1 and 24");
            }

            if(!CalendarManager.doesExist(fileLocation)){
                throw new CommandParsingException("ERROR: Given calendar does not exist");
            }

            Calendar calendar =  fo.openCalendar(fileLocation);
            return new FindSlotWithCommand(dateFrom, hours, currentCalendar, calendar);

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
        return  ">findSlotWith <fromDate> <hours> <calendar> - finds an available date for an event spanning given amount of hours synchronized with a given calendar";
    }
}
