package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.SlotFinder;

import java.time.LocalDate;
import java.util.Set;


/**
 * Command responsible for finding synchronized slots
 * between two calendars.
 * <p>
 *      The actual searching logic is delegated to {@link SlotFinder}, which is
 *      executed separately for each calendar.
 * </p>
 */
public class FindSlotWithCommand implements CLICommand {

    /**
     * The starting date for the search.
     */
    private LocalDate fromDate;
    /**
     * Required duration for slots in hours.
     */
    private int hours;

    /**
     * The calendar that is currently opened in the program.
     */
    private Calendar currentCalendar;
    /**
     * The second calendar used in the comparison.
     */
    private Calendar calendar;

    /**
     * Constructs a new FindSlotWithCommand.
     *
     * @param fromDate the starting date for the search.
     * @param hours the required duration for a slot.
     * @param currentCalendar the primary calendar.
     * @param calendar the second calendar.
     */
    public FindSlotWithCommand(LocalDate fromDate, int hours, Calendar currentCalendar, Calendar calendar) {
        this.fromDate = fromDate;
        this.hours = hours;
        this.currentCalendar = currentCalendar;
        this.calendar = calendar;
    }

    /**
     * Executes the synchronized slot search.
     * <p>
     *     Finds available slots in the first and second calendars then
     *     finds an intersection between those.
     * </p>
     *
     * @return String representing the set of available dates for both of the calendars.
     * Or a message informing of the failure of the operation.
     */
    @Override
    public String action(){

        SlotFinder sf = new SlotFinder(currentCalendar, hours, fromDate);
        Set<LocalDate> s1 = sf.findDatesWithAvailableSlots();

        sf.setCalendar(calendar);
        Set<LocalDate> s2 = sf.findDatesWithAvailableSlots();

        s1.retainAll(s2);
        if (s1.isEmpty()) {
            return "couldn't find a synchronized date with a slot of " + hours + " hours";
        }
        return "found synchronized dates with a slot of " + hours + " hours:\n" +  Print.getAvailableSlots(s1);
    }
}
