package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.*;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.mergeMenuHandling.MergeSubMenu;
import bg.tu_varna.sit.f24621743.userInputHandling.ReadInputException;

import java.util.ArrayList;

/**
 * Command that merges events from one calendar
 * into another while resolving conflicts.
 * <p>
 *      Events from the given calendar are
 *      attempted to be added to the current calendar. If conflicts
 *      occur, they are handled through a {@link Menu}.
 * </p>
 * <p>
 * This command uses {@link MergeSubMenu} to resolve conflicts interactively.
 * </p>
 */
public class MergeCommand implements CLICommand {

    /**
     * The calendar receiving merged events.
     */
    private Calendar currentCalendar;
    /**
     * The calendar from which the events are taken.
     */
    private Calendar calendar;

    /**
     * Submenu responsible for resolving event conflicts.
     */
    private Menu subMenu = new MergeSubMenu();

    /**
     * Constructs a new MergeCommand.
     *
     * @param currentCalendar the calendar that is opened, and the one taking new events.
     * @param calendar the calendar from which new events are sourced.
     */
    public MergeCommand(Calendar currentCalendar, Calendar calendar) {
        this.currentCalendar = currentCalendar;
        this.calendar = calendar;
    }

    /**
     * Executes the merge operation between two calendars.
     *
     * <p>
     *     Iterates through all the interfiering events and invokes {@code handleinput()} method
     *     from {@link MergeSubMenu} to get new values for an overlapping event.
     * </p>
     *
     * @return confirmation message.
     */
    @Override
    public String action() {

        ArrayList<Event> interfieringEvents = findInterfieringEvents();

        for (Event e : interfieringEvents) {

            Event e2 = currentCalendar.findEvent(e.getDate(), e.getStartTime());
            subMenu.start(new String[]{e.toString(), e2.toString()});

            try{
                subMenu.handleInput();
            }
            catch(ReadInputException | CommandParsingException | FileNotOpenException ex){
                System.out.println(ex.getMessage());
            }
        }
        subMenu.exit();
        return "Merge command has terminated";
    }

    /**
     * Finds events from the second calendar that interfere
     * with events in the current calendar.
     *
     * @return a list of conflicting events.
     */
    private ArrayList<Event> findInterfieringEvents(){
        ArrayList<Event> result = new ArrayList<>();
        for(Event e : calendar.getEvents()){
            try{
                currentCalendar.addEvent(e);
            }catch (InterferingEventException ex){
                result.add(e);
            }
        }
        return result;
    }
}