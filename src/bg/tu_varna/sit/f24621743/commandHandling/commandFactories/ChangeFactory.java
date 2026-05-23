package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.ChangeCommand;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Factory responsible for creating {@link ChangeCommand} instances.
 * This factory parses user input parameters and validates them.
 *
 */
public class ChangeFactory implements CommandFactory{

    /**
     * Parses and validates the parameters then creates a {@link ChangeCommand} instance.
     *
     * @param parameters arguments that are needed for the operation:
     *                   <ul>
     *                       <li>[0] date</li>
     *                       <li>[1] start time</li>
     *                       <li>[2] option</li>
     *                       <li>[3] new Value</li>
     *                   </ul>
     *
     * @return {@link ChangeCommand} instance.
     *
     * @throws CommandParsingException if parameters are invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar calendar = ActiveCalendar.getActiveCalendar();
        DateTimeFormatter datePattern = Event.getDatePattern();
        DateTimeFormatter timePattern = Event.getTimePattern();

        if (parameters.length != 4) {
            throw new CommandParsingException("ERROR: Command change requires 4 parameters");
        }
        try{
            LocalDate date = LocalDate.parse(parameters[0], datePattern);
            LocalTime startTime = LocalTime.parse(parameters[1], timePattern);
            String option = parameters[2];
            String newValue = parameters[3];

            Event target = calendar.findEvent(date, startTime);
            if(target == null){
                throw new CommandParsingException("ERROR: event with this date and start time does not exist");
            }

            return new ChangeCommand(target, option, newValue, calendar);
        }
        catch(DateTimeParseException e){
            throw new CommandParsingException("ERROR: Command change requires a valid date/time format");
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
        return ">change <date> <startTime> <option> <newValue> - changes one of date, startTime, endTime, name, note to a newValue";
    }
}