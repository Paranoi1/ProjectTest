package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CommandExecutionException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.ChangeCommand;

/**
 * Abstraction for a strategy pattern
 * <p>
 * Allows for an effortless way to add new functionalities for the {@link ChangeCommand}
 */
public interface ChangeEvent {
    /**
     * Applies the change to the event.
     *
     * @param event to be changed.
     * @param value represents the new value that is going to be changed.
     * @param calendar the calendar containing the event.
     *
     * @throws CommandExecutionException if something went wrong during an execution (ex. date or time values are invalid).
     */
    void apply(Event event, String value, Calendar calendar) throws CommandExecutionException;
}
