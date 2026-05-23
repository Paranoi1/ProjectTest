package bg.tu_varna.sit.f24621743.calendar;


import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class responsible for parsing raw {@code String} data
 * into {@link Event} objects.
 */
public class EventParser {
    /**
     * Formatter used for parsing event dates.
     */
    private static DateTimeFormatter datePattern = Event.getDatePattern();
    /**
     * Formatter used for parsing event times.
     */
    private static DateTimeFormatter timePattern = Event.getTimePattern();

    /**
     * Parses a string array into an {@link Event}. Using date/time formats
     * set in {@link Event} class static variables. Uses {@code buildEvent()} method to construct
     * an {@link Event} object.
     * <p>
     *      Expected values of the array:
     *      <ul>
     *          <li>[0] - date</li>
     *          <li>[1] - start time</li>
     *          <li>[2] - end time</li>
     *          <li>[3] - name</li>
     *          <li>[4] - note</li>
     *          <li>[5] - holiday/workday </li>
     *      </ul>
     * </p>
     *
     * @param parameters array containing event data
     * @return the constructed {@link Event}
     * @throws CommandParsingException if the event cannot be parsed because of wrong parameters[] values
     * or invalid date/time formats
     */

    public static Event parsEvent(String[] parameters) {

        try {
            return buildEvent(
                    parameters[0],
                    parameters[1],
                    parameters[2],
                    parameters[3],
                    parameters[4],
                    "holiday".equalsIgnoreCase(parameters[5])
            );

        } catch (ArrayIndexOutOfBoundsException e) {
            throw new CommandParsingException("ERROR: Invalid parameters/date format");
        }
    }

    /**
     * Parses date and time values into a {@link Event} without name, description and a holiday status.
     *
     * @param date the event date.
     * @param startTime the event start time.
     * @param endTime the event end time.
     * @return the constructed {@link Event}.
     */
    public static Event parsEvent(String date, String startTime, String endTime) {

        return buildEvent(date, startTime, endTime, null, null, false);
    }


    /**
     * Parses date and time values into a {@link Event} without a holiday status.
     *
     * @param date the event date.
     * @param startTime the event start time.
     * @param endTime the event end time.
     * @param name the name of the event.
     * @param description one-word description of the event.
     * @return the constructed {@link Event} object.
     */
    public static Event parsEvent(String date, String startTime, String endTime, String name, String description) {
        return buildEvent(date, startTime, endTime, name, description, false);
    }

    /**
     * Private utility method that is used by all other parsing method in the class.
     * Validates all the given parameters before creating and instance of the {@link Event} class.
     *
     * @param date the event date.
     * @param startTime the event start time.
     * @param endTime the event end time.
     * @param name the name of the event.
     * @param note one-word description of the event.
     * @param holiday whether it's a holiday or not.
     * @return event object with all the values in it.
     *
     * @throws CommandParsingException failed to validate date/time values.
     */
    private static Event buildEvent(String date, String startTime, String endTime, String name, String note, boolean holiday) throws CommandParsingException {
        try {
            LocalDate testDate = LocalDate.parse(date, datePattern);
            LocalTime testStartTime = LocalTime.parse(startTime, timePattern);
            LocalTime testEndTime = LocalTime.parse(endTime, timePattern);

            return new Event(testDate, testStartTime,  testEndTime, name, note, holiday);

        } catch (DateTimeParseException e) {
            throw new CommandParsingException("ERROR: Invalid parameters/date format");
        }
    }
}
