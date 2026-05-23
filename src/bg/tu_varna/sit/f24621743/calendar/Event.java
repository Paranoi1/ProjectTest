package bg.tu_varna.sit.f24621743.calendar;


import java.security.InvalidParameterException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Represents a calendar event with a date, start time,
 * end time, name, note, and a holiday status.
 */

public class  Event{
    /**
     * The date of the event.
     */
    private LocalDate date;
    /**
     * The start time of the event.
     */
    private LocalTime startTime;
    /**
     * The end time of the event.
     */
    private LocalTime endTime;
    /**
     * The name of the event.
     */
    private String name;
    /**
     * The short description of the event.
     */
    private String note;
    /**
     * Holiday status of the event.
     */
    private boolean holiday;
    /**
     * date formatting used for all the events in the program.
     */
    private static DateTimeFormatter datePattern = DateTimeFormatter.ofPattern("dd/MM/yy");
    /**
     * time formatting used for all the events in the program.
     */
    private static DateTimeFormatter timePattern = DateTimeFormatter.ofPattern("H:mm");

    /**
     * Returns the format pattern used for the time parsing.
     *
     * @return time formatter.
     */
    public static DateTimeFormatter getTimePattern() {
        return timePattern;
    }

    /**
     * Returns the format pattern used for the date parsing.
     *
     * @return date formatter.
     */
    public static DateTimeFormatter getDatePattern() {
        return datePattern;
    }


    /**
     * Constructs an Event instance.
     *
     * @param date date of the event.
     * @param startTime time on which the event begins.
     * @param endTime time on which the event ends.
     * @param name name of the event.
     * @param note description of the event.
     * @param holiday whether it's a holiday or not
     */
    public Event(LocalDate date, LocalTime startTime, LocalTime endTime, String name, String note, boolean holiday) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.name =  name;
        this.note = note;
        this.holiday = holiday;
    }

    /**
     * Returns the event end time.
     *
     * @return the end time
     */
    public LocalTime getEndTime() {
        return endTime;
    }


    /**
     * ToString implementation for the event.
     *
     * @return {@code  String} representation of the event.
     */
    @Override
    public String toString() {
        String holiday = "workday";
        if(this.holiday)
            holiday = "holiday";

        return date.format(datePattern) + " " + startTime.format(timePattern) + " " + endTime.format(timePattern) + " " + name + " " + note + " " + holiday;
    }

    /**
     * Returns a new event instance with the updated values of date, start time, end time;
     * name, note and holiday status stay the same as the current instance
     *
     * @param date the new event date.
     * @param startTime the new start time.
     * @param endTime the new end time.
     * @return the updated event instance.
     */
    public Event getEventWithNewValues(LocalDate date, LocalTime startTime, LocalTime endTime) {
        Event result = this;
        result.setDate(date);
        result.setStartTime(startTime);
        result.setEndTime(endTime);

        return result;
    }

    /**
     * Returns the event date.
     *
     * @return the event date.
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the event start time.
     *
     * @return the start time.
     */
    public LocalTime getStartTime() {
        return startTime;
    }

    /**
     * Sets the holiday status of the event.
     *
     * @param holiday the holiday status
     */
    public void setHoliday(boolean holiday) {
        this.holiday = holiday;
    }

    /**
     * Returns the event name.
     *
     * @return the event name
     */
    public String getName() {
        return name;
    }
    /**
     * Returns the event note.
     *
     * @return the event note
     */
    public String getNote() {
        return note;
    }
    /**
     * Returns whether the event is marked as a holiday.
     *
     * @return {@code true} if the event is a holiday;
     *         {@code false} otherwise
     */
    public boolean isHoliday() {
        return holiday;
    }
    /**
     * Sets the event date.
     *
     * @param date the new event date
     */
    public void setDate(LocalDate date) {
        this.date = date;
    }
    /**
     * Sets the event end time.
     *
     * @param endTime the new event end time
     */
    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
    /**
     * Sets the event name.
     *
     * @param name the new event name
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Sets the event note.
     *
     * @param note the new event note
     */
    public void setNote(String note) {
        this.note = note;
    }
    /**
     * Sets the event start time.
     *
     * @param startTime the new start time
     */
    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    /**
     * equals implementation for the event.
     * <p>
     * Two events are considered equal if they have the same
     * date and start time.
     *
     * @param o the event to compare to.
     * @return {@code true} if the events are equal;
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Event event)) return false;
        return Objects.equals(date, event.date) && Objects.equals(startTime, event.startTime);
    }
    /**
     * Returns the hash code of the event.
     *
     * @return the event hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(date, startTime);
    }

    /**
     * Returns the duration of the event in hours.
     *
     * @return the event duration in hours
     */
    public double getBusyTime(){
        long minutes = startTime.until(endTime, ChronoUnit.MINUTES);
        return  minutes / 60.0;
    }

}
