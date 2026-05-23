package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.calendar.EventParser;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.UnbookCommand;

import java.time.format.DateTimeParseException;

/**
 * Factory responsible for creating {@link UnbookCommand} instances.
 * <p>
 * This factory parses user input parameters and validates them
 */
public class UnbookFactory implements CommandFactory{


    /**
     * Creates a {@link UnbookCommand} instance.
     * <p>
     * Delegates the creation of target event to {@link EventParser}.
     * Then the {@link Event} with the same parameters as the constructed one will be
     * removed from the currently opened calendar.
     *
     * @param parameters arguments that are needed to unbook an event:
     *                   <ul>
     *                       <li>[0] date</li>
     *                       <li>[1] start time</li>
     *                       <li>[2] end time</li>
     *                   </ul>
     *
     * @return {@link UnbookCommand} instance.
     *
     * @throws CommandParsingException if parameters are invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        Calendar calendar = ActiveCalendar.getActiveCalendar();

        if(calendar.getFile() == null){
            throw new FileNotOpenException("File not open");
        }

        if (parameters.length != 3) {
            throw new CommandParsingException("ERROR: Command unbook requires 3 parameters");
        } else{
            try{
                String date = parameters[0];
                String startTime = parameters[1];
                String endTime = parameters[2];
                Event target = EventParser.parsEvent(date, startTime,  endTime);

                return new UnbookCommand(calendar, target);

            }
            catch(DateTimeParseException e){
                throw new CommandParsingException("ERROR: Command unbook requires a valid date/time format");
            }
        }

    }
    @Override
    public String toString() {
        return ">unbook <date> <startTime> <endTime> - cancels the event with a given date, startTime and an endTime";
    }
}
