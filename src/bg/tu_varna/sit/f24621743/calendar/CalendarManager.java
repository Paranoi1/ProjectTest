package bg.tu_varna.sit.f24621743.calendar;


import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * Class that holds a static map of available Calendars to work with
 * <p>
 * Provides a getter method and a method for checking if a {@link Calendar} on a given
 * file location exists.
 */

public class CalendarManager {
    private static Map<File, Calendar> calendars = new HashMap<File, Calendar>();

    /**
     * Adds a {@link Calendar} to the map of available calendars if it's not already in it creates an instance
     * of {@link Calendar}, then returns it.
     * @param file calendar file to get.
     * @return calendar that is stored inside a given txt file.
     */
    public static Calendar getCalendar(File file) {
        return calendars.computeIfAbsent(file, Calendar::new);
    }

    /**
     * Checks if a calendar with a given file location does exist.
     * @param fileLocation location to check.
     * @return {@code true} if a calendar does exist.
     */
    public static boolean doesExist(String fileLocation) {
        File file = new File(fileLocation);
        return file.exists();
    }

}
