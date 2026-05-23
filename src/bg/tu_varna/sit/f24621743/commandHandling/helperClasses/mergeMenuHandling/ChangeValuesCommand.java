package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.mergeMenuHandling;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandExecutionException;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Command responsible for updating values of one of conflicting events.
 */
public class ChangeValuesCommand implements CLICommand {
    /**
     * The event being modified.
     */
    private Event e;
    /**
     * New date value to apply to the event.
     */
    private LocalDate date;
    /**
     * New start time value to apply to the event.
     */
    private LocalTime startTime;
    /**
     * New end time value to apply to the event.
     */
    private LocalTime endTime;

    /**
     * Constructs a new ChangeValuesCommand.
     *
     * @param e the event to modify.
     * @param date the new date.
     * @param startTime the new start time.
     * @param endTime the new end time.
     */
    public ChangeValuesCommand(Event e, LocalDate date, LocalTime startTime, LocalTime endTime) {
        this.e = e;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    /**
     * Executes the update operation.
     * <p>
     *      Creates a modified version of the event using the provided values
     *      and adds it to the active calendar.
     * </p>
     *
     * @return confirmation message.
     *
     * @throws CommandExecutionException if the update cannot be applied (ex. new values of the event overlap already existing event).
     */
    @Override
    public String action() throws CommandExecutionException {
        ActiveCalendar.getActiveCalendar().addEvent(e.getEventWithNewValues(date, startTime, endTime));
        return "Values has been changed";
    }
}
