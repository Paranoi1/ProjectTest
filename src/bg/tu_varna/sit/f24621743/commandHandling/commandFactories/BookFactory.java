package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.calendar.EventParser;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.BookCommand;

import java.security.InvalidParameterException;

import java.time.format.DateTimeParseException;

/**
 * Factory responsible for creating {@link BookCommand} instances.
 *
 * <p>
 *      Parses user input parameters and validates them. Constructs
 *      an {@link Event} which is then given to a {@link BookCommand}.
 * </p>
 */
public class BookFactory implements CommandFactory{

    /**
     * Creates a {@link BookCommand} instance.
     * Delegates event creation to {@link EventParser}.
     *
     * @param parameters arguments that are needed to book an event:
     *                   <ul>
     *                       <li>[0] date</li>
     *                       <li>[1] start time</li>
     *                       <li>[2] end time</li>
     *                       <li>[3] name</li>
     *                       <li>[4] note</li>
     *                   </ul>
     *
     * @return {@link BookCommand} instance.
     *
     * @throws CommandParsingException if parameters are invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {

        Calendar calendar = ActiveCalendar.getActiveCalendar();

        if (parameters.length != 5) {
            throw new CommandParsingException("ERROR: Command book requires 5 parameters");
        }

        try {
            String date = parameters[0];
            String startTime = parameters[1];
            String endTime = parameters[2];
            String name = parameters[3];
            String description = parameters[4];

            Event event = EventParser.parsEvent(date, startTime, endTime, name, description);
            return new BookCommand(calendar, event);

        } catch (DateTimeParseException | InvalidParameterException e) {
            throw new CommandParsingException("ERROR: Invalid date/time or event format");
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
        return ">book <date> <startTime> <endTime> <name> <description> - books an event in the calendar";
    }
}
