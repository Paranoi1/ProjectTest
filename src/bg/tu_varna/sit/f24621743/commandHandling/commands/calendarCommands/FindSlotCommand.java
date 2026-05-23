package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;


import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.SlotFinder;

import java.time.LocalDate;

import java.util.*;

/**
 * Command that searches for available time slots in a calendar.
 * <p>
 *      The actual searching logic is delegated to {@link SlotFinder}.
 * </p>
 */
public class FindSlotCommand implements CLICommand {

    /**
     * The starting date for the search.
     */
    private LocalDate fromDate;
    /**
     * Required duration for the slots.
     */
    private int hours;
    /**
     * Currently opened calendar, containing the events.
     */
    private Calendar calendar;

    /**
     * Constructs a new FindSlotCommand.
     *
     * @param fromDate the date from which the search begins.
     * @param hours the required number hours for each slot.
     * @param calendar the calendar to search in.
     */
    public FindSlotCommand(LocalDate fromDate, int hours, Calendar calendar) {
        this.fromDate = fromDate;
        this.hours = hours;
        this.calendar = calendar;
    }


    /**
     * Executes the slot finding operation.
     * <p>
     *      Uses {@link SlotFinder} to find all dates containing
     *      a free a slot with valid duration in hours.
     * </p>
     *
     * @return string representation of a list with dates that have available slots.
     */
    @Override
    public String action() {
        SlotFinder slotFinder = new SlotFinder(calendar, hours, fromDate);
        Set<LocalDate> result = slotFinder.findDatesWithAvailableSlots();

        if (result.isEmpty()) {
            Print.displayMessage("couldn't find date with a slot of " + hours + " hours");
        }
        else {
            Print.displayMessage("found dates with a slot of " + hours + " hours: ");
        }
        return Print.getAvailableSlots(result);
    }
}
