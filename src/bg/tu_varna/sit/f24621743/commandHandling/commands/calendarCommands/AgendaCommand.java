package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Command responsible for displaying the agenda for a specific date.
 * <p>
 *      The command gets all the events with the
 *      specified date then sorts them chronologically
 *      and returns them as a formatted string.
 * </p>
 */
public class AgendaCommand implements CLICommand {

    /**
     * The target date for which events are displayed.
     */
    private LocalDate date;
    /**
     * The calendar containing the events.
     */
    private Calendar calendar;

    /**
     * Constructs a new AgendaCommand.
     *
     * @param date the date for which the agenda is displayed.
     * @param calendar the calendar containing events.
     */
    public AgendaCommand(LocalDate date, Calendar calendar) {
        this.date = date;
        this.calendar = calendar;
    }

    /**
     * Executes the agenda command.
     * <p>
     * All the events with the same date are put in the same list,
     * sorted by start time, and converted into a string.
     * </p>
     *
     * @return chronological list of events for the specified date.
     */
    @Override
    public String action() {
        List<Event> dateEvents = new ArrayList<Event>();

        for (Event e : calendar.getEvents()){
            if(e.getDate().equals(date)){
               dateEvents.add(e);
            }
        }
        dateEvents.sort(Comparator.comparing(Event::getStartTime));
        return Print.getEvents(dateEvents);
    }
}
