package bg.tu_varna.sit.f24621743.commandHandling.helperClasses;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindSlotCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindSlotWithCommand;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Utility class that finds available time slots
 * in a calendar. Used by {@link FindSlotCommand} and {@link FindSlotWithCommand}
 * <p>
 * Class methods search workday events and determine which dates
 * contain a slot with a given amount of hours.
 */
public class SlotFinder {

    /**
     * The starting point of the search.
     */
    private LocalDate fromDate;
    /**
     * Required slot duration.
     */
    private int hours;
    /**
     * the calendar to search.
     */
    private Calendar calendar;
    /**
     * Lower bound of the workday.
     */
    private LocalTime bottomLimit = LocalTime.of(8, 0);
    /**
     * Upper bound of the workday.
     */
    private LocalTime upperLimit = LocalTime.of(17, 0);

    /**
     * Creates a new SlotFinder instance.
     *
     * @param calendar the calendar to search.
     * @param hours the required free slot duration in hours.
     * @param fromDate the starting date for the search.
     */
    public SlotFinder(Calendar calendar, int hours, LocalDate fromDate) {
        this.calendar = calendar;
        this.hours = hours;
        this.fromDate = fromDate;
    }
    /**
     * Finds all dates containing an available slot large enough
     * to fit the required number of hours.
     * <p>
     * The search considers only workday events occurring on or
     * after the specified starting date, takes in consideration
     * lower and upper bounds of a search.
     * </p>
     *
     * @return a set of dates with available time slots.
     *
     */
    public Set<LocalDate> findDatesWithAvailableSlots() {

        List<Event> events = getSortedTimeLine();
        List<LocalTime> startTimes = new ArrayList<>();
        List<LocalTime> endTimes = new ArrayList<>();

        Set<LocalDate> resultDates = new HashSet<>();

        LocalDate currentDate = null;
        for (int i = 0; i < events.size(); i++) {
            Event e = events.get(i);

            if (!e.getDate().equals(currentDate)) {
                startTimes.clear();
                endTimes.clear();

                currentDate = e.getDate();
            }

            startTimes.add(e.getStartTime());
            endTimes.add(e.getEndTime());

            if (i == events.size() - 1 || !events.get(i + 1).getDate().equals(currentDate)) {
                startTimes.add(upperLimit);
                endTimes.add(bottomLimit);

                startTimes.sort(Comparator.comparing(LocalTime::getHour).thenComparing(LocalTime::getMinute));
                endTimes.sort(Comparator.comparing(LocalTime::getHour).thenComparing(LocalTime::getMinute));

                if (startTimes.getFirst().isBefore(bottomLimit) && endTimes.getLast().isAfter(upperLimit)) {
                    continue;
                }

                if (fitsSlot(startTimes, endTimes, hours)){
                    resultDates.add(currentDate);
                }
            }
        }
        return resultDates;
    }

    /**
     * Gets a list of workday events after a certain date from a calendar, then sorts in chronologically.
     *
     * @return sorted list of events
     */
    private List<Event> getSortedTimeLine(){
        List<Event> result = calendar.getWorkdayEventsAfterDate(fromDate);
        result.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getStartTime));
        return result;
    }

    /**
     * Determines whether the timeline, parsed as a list of start and end times,
     * has a slot with given amount of hours.
     *
     * @param startTimes sorted list of event start times.
     * @param endTimes sorted list of event end times.
     * @param hours required slot duration.
     *
     * @return {@code true} if a valid slot exists.
     */
    private boolean fitsSlot(List<LocalTime> startTimes, List<LocalTime> endTimes, int hours){

        for (int i = 0; i < startTimes.size(); i++) {
            LocalTime t1 = startTimes.get(i);
            LocalTime t2 = endTimes.get(i);

            long slotTime = t2.until(t1, ChronoUnit.MINUTES);

            if(slotTime > 0 && slotTime/60.0 >= hours){
                return true;
            }
        }
        return false;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }
}