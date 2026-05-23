package bg.tu_varna.sit.f24621743.calendar;

import bg.tu_varna.sit.f24621743.commandHandling.InterferingEventException;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


/**
 * Represents a calendar containing a list of events.
 * <p>
 * The calendar has methods for adding, removing, searching, and filtering events,
 * with checks for no overlapping events to be added.
 */
 public class Calendar {
    /**
     * The list of events stored in this calendar.
     */
    private List<Event> events;
    /**
     * The txt file in which the calendar is stored.
     */
    private File file;

    /**
     * Creates a new calendar associated with the given txt file.
     *
     * @param file the txt file that has an association with the calendar.
     */
    public Calendar(File file) {
        events = new ArrayList<>();
        this.file = file;
    }

    /**
     * Adds an {@link Event} to the calendar.
     * <p>
     * The {@link Event} is added only if an identical event does not already exist or
     * the event does not overlap with existing events.
     *
     * @param event the event to add.
     * @throws InterferingEventException if the event already exists or overlaps with another event.
     */
    public void addEvent(Event event) throws InterferingEventException {
        if(!this.events.contains(event) && hasNoOverlap(event)) {
            events.add(event);
        }
        else  {
            throw new InterferingEventException("ERROR: Event already exists or is not interfering with an already existing event");
        }
    }

    /**
     * Returns the copy the event list.
     *
     * @return a new list with all the events in the calendar.
     */
    public List<Event> getEvents(){
        return new ArrayList<>(events);
    }
    /**
     * Removes the given {@link Event} from the calendar.
     *
     * @param event the event to remove
     */
    public void removeEvent(Event event){
        events.remove(event);
    }
    /**
     * Removes all the events from the calendar.
     */
    public void clearCalendar() {
        events.clear();
    }
    /**
     * Finds an event by its date and start time.
     *
     * @param date the event date.
     * @param startTime the event start time.
     * @return the matching event, or {@code null} if no event is found
     */
    public Event findEvent(LocalDate date, LocalTime startTime) {
        for(Event e : events){
            if(e.getDate().equals(date) && e.getStartTime().equals(startTime)){
                return e;
            }
        }
        return null;
    }
    /**
     * ToString implementation for all the events in the calendar.
     *
     * @return a string containing all events
     */
    @Override
    public String toString() {
        return Print.getEvents(events);
    }
    /**
     * Getter for the txt file in which calendar is stored.
     *
     * @return the calendar file
     */
    public File getFile() {
        return file;
    }

    /**
     * Returns all the events on and between the dates.
     *
     * @param dateFrom the start date.
     * @param dateTo the end date.
     * @return a list of events within the specified date range.
     */

    public List<Event> getEventsBetweenDates (LocalDate dateFrom, LocalDate dateTo) {
        List<Event> localEvents = new ArrayList<>();
        for (Event e : events) {
            if ((e.getDate().isAfter(dateFrom) || e.getDate().isEqual(dateFrom))
                    && (e.getDate().isBefore(dateTo) || e.getDate().isEqual(dateTo))) {
                localEvents.add(e);
            }
        }
        return localEvents;
    }

    /**
     * Returns all workday events on or after the given date.
     *
     * @param dateFrom the starting date.
     * @return a list of workday events after the specified date.
     */

    public List<Event> getWorkdayEventsAfterDate (LocalDate dateFrom) {
        List<Event> localEvents = new ArrayList<>();
        for (Event e : events) {
            if(e.getDate().isAfter(dateFrom) || e.getDate().equals(dateFrom) && !e.isHoliday()) {
                localEvents.add(e);
            }
        }
        return localEvents;
    }

    /**
     * Checks whether the specified event can be added
     * without interfiering existing events.
     *
     * @param target the event to validate.
     * @return {@code true} if the event does not overlap.
     */
    private boolean hasNoOverlap(Event target){

        for(Event e : events){
            if (target.getDate().isEqual(e.getDate())) {
                if (target.getStartTime().isBefore(e.getEndTime()) && target.getEndTime().isAfter(e.getStartTime()) ) {
                    return false;
                }
            }
        }
        return true;
    }
}