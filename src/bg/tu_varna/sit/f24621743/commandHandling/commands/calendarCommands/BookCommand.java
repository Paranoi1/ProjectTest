package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.*;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Command responsible for adding an {@link Event}
 * into a specific {@link Calendar}.
 *
 */
public class BookCommand implements CLICommand {

    /**
     * The target calendar where the event will be booked.
     */
    private Calendar calendar;
    /**
     * The event to be added to the calendar.
     */
    private Event event;

    /**
     * Constructs a new BookCommand.
     *
     * @param calendar the calendar where the event will be added.
     * @param event the event to be booked.
     */
    public BookCommand(Calendar calendar, Event event) {
        this.calendar = calendar;
        this.event = event;
    }

    /**
     * Adds an event to the calendar.
     * <p>
     *     Attempts to add the event to the calendar.
     *</p>
     *
     * @return confirmation message.
     *
     * @throws CommandExecutionException if the event cannot be added
     * due to overlapping with other events.
     *
     */

    @Override
    public String action() throws CommandExecutionException {
        try{
            calendar.addEvent(event);
        }catch(InterferingEventException e){
            throw new CommandExecutionException(e.getMessage());
        }
        return "The event has been added to the calendar";
    }
}
