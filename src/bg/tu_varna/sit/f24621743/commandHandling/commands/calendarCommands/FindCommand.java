package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;

import java.util.ArrayList;
import java.util.List;


/**
 * Command responsible for searching events in a calendar
 * based on a text input.
 * <p>
 *      The search is performed over both the event name and description.
 *      Any event that has a target string in either field will be
 *      included in the result.
 * </p>
 */
public class FindCommand implements CLICommand {

    /**
     * Keyword used to filter events.
     */
    private String target;
    /**
     * Calendar containing the events to search.
     */
    private Calendar calendar;

    /**
     * Constructs a new FindCommand.
     *
     * @param target the search keyword.
     * @param calendar the calendar to search in.
     */
    public FindCommand(String target, Calendar calendar) {
        this.target = target;
        this.calendar = calendar;
    }


    /**
     * Executes the search operation.
     * <p>
     *      Iterates through all events in the calendar and puts those,
     *      that contain a target string in name or note, in a list.
     * </p>
     *
     * @return string containing all events from the list.
     */

    @Override
    public String action() {
        List<Event> events = new ArrayList<>();
        for (Event e : calendar.getEvents()){
            if(e.getName().contains(target) || e.getNote().contains(target)){
                events.add(e);
            }
        }
        return Print.getEvents(events);
    }
}
