package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.mergeMenuHandling;

import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * This class is needed for {@link ChangeFirstEventFactory} and {@link ChangeSecondEventFactory}
 * to share the same validating logic. As the only difference between those two, is what event is going to be
 * changed.
 */
public class NewValuesValidator {

    /**
     * Validates the new values for a given event.
     *
     * @param e event to be changed.
     * @param parameters new values for the given event.
     *
     * @return an instance of {@link ChangeValuesCommand} for {@link ChangeFirstEventFactory} or
     * {@link ChangeSecondEventFactory} to work with
     *
     * @throws CommandParsingException if wrong amount of arguments were added,
     * invalid date/time formats or new values are the same as the old ones
     */
    CLICommand getChangeValuesCommand(Event e, String[] parameters) throws CommandParsingException {
        DateTimeFormatter datePattern = Event.getDatePattern();
        DateTimeFormatter timePattern = Event.getTimePattern();

        if(parameters.length != 3){
            throw new CommandParsingException("ERROR: command takes 3 parameters");
        }

        try{
            LocalDate date = LocalDate.parse(parameters[0], datePattern);
            LocalTime startTime = LocalTime.parse(parameters[1], timePattern);
            LocalTime endTime = LocalTime.parse(parameters[2], timePattern);

            if(e.getDate().equals(date) && e.getStartTime().equals(startTime) && e.getEndTime().equals(endTime)){
                throw new CommandParsingException("ERROR: date/time values didn't change");
            }

            return new ChangeValuesCommand(e, date, startTime, endTime);

        }catch(DateTimeParseException ex){
            throw new CommandParsingException("ERROR: invalid date/time format");
        }
    }

}
