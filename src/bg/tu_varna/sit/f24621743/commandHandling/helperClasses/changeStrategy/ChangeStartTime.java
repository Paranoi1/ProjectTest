package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CommandExecutionException;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.InterferingEventException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
/**
 * Strategy implementation responsible for changing the start time of an event.
 */
public class ChangeStartTime implements ChangeEvent{

    /**
     * Creates a modified copy of the event with an updated start time and replaces the original event in the calendar.
     *
     * @param event to be changed.
     * @param value represents the new value that is going to be changed.
     * @param calendar the calendar containing the event.
     *
     * @throws CommandExecutionException if the time format is invalid, or
     * it overlaps with an already existing event.
     */
    @Override
    public void apply(Event event, String value, Calendar calendar) throws CommandExecutionException {
        DateTimeFormatter timePattern = Event.getTimePattern();

        try{
            LocalTime startTime = LocalTime.parse(value, timePattern);
            Event tempEvent = new Event(event.getDate(), startTime, event.getEndTime(), event.getName(), event.getNote(), event.isHoliday());

            calendar.removeEvent(event);
            try {
                calendar.addEvent(tempEvent);
            } catch (InterferingEventException e) {
                calendar.addEvent(event);
                throw new CommandExecutionException("ERROR: event overlaps another event");
            }

        }
        catch(DateTimeParseException e){
            throw new CommandExecutionException("ERROR: Invalid date format");
        }
    }
}
