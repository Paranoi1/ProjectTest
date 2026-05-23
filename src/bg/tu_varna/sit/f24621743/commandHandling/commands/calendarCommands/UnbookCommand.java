package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;


/**
 * Command responsible for removing an event from the calendar.
 * <p>
 *      The command searches for an event matching the specified target
 *      and removes it from the calendar if found.
 * </p>
 */
public class UnbookCommand implements CLICommand {

    /**
     * The currently opened calendar.
     */
    private Calendar calendar;

    /**
     * The event to remove.
     */
    private Event target;

    /**
     * Constructs a new UnbookCommand.
     *
     * @param calendar the calendar to remove the event from.
     * @param target the event to remove.
     */
    public UnbookCommand(Calendar calendar, Event target) {
        this.calendar = calendar;
        this.target = target;
    }

    /**
     * Executes the unbooking operation.
     * <p>
     *      Iterates through all the events in the calendar and removes an
     *      event that matches the target.
     * </p>
     *
     * @return confirmation message.
     */
    @Override
    public String action() {

        for(Event e : calendar.getEvents()){
            if(e.equals(target) && e.getEndTime().equals(target.getEndTime())){
                calendar.removeEvent(e);
            }
        }
        return "Event has been removed";
    }
}
