package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CommandExecutionException;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.InterferingEventException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Strategy implementation responsible for changing the date of an event.
 */
public class ChangeDate implements ChangeEvent {

    /**
     * Creates a modified copy of the event with an updated date and replaces the original event in the calendar.
     *
     * @param event to be changed.
     * @param value represents the new value that is going to be changed.
     * @param calendar the calendar containing the event.
     *
     *
     * @throws CommandExecutionException if the date format is invalid or
     * an event with the same date and start time already exists.
     */
    @Override
    public void apply(Event event, String value, Calendar calendar) throws CommandExecutionException {
        DateTimeFormatter datePattern = Event.getDatePattern();

        try{
            LocalDate date = LocalDate.parse(value, datePattern);
            Event tempEvent = new Event(date, event.getStartTime(), event.getEndTime(), event.getName(), event.getNote(), event.isHoliday());

            if(calendar.getEvents().contains(tempEvent)){
                throw new CommandExecutionException("ERROR: event with this date and time already exists");
            }
            else {
                calendar.addEvent(tempEvent);
                calendar.removeEvent(event);
            }

        }
        catch(DateTimeParseException e){
            throw new CommandExecutionException("ERROR: Invalid date format");
        }

    }
}
