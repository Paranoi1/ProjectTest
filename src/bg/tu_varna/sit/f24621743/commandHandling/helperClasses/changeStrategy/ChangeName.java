package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
/**
 * Strategy implementation responsible for changing the name of an event.
 */
public class ChangeName implements ChangeEvent{

    /**
     * Creates a modified copy of the event with an updated name and replaces the original event in the calendar.
     *
     * @param event to be changed.
     * @param value represents the new value that is going to be changed.
     * @param calendar the calendar containing the event.
     */
    @Override
    public void apply(Event event, String value, Calendar calendar) {
        event.setName(value);
    }
}
