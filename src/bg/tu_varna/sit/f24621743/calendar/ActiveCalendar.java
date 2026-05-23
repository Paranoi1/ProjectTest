package bg.tu_varna.sit.f24621743.calendar;

import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;

/**
 * Holds the currently active calendar instance for the application.
 * <p>
 * Class has static setter and getter for the instance,
 * as well as method for checking if the program has a calendar loaded.
 */
public class ActiveCalendar {

    /**
     * Currently active calendar.
     */
    private static Calendar activeCalendar;


    /**
     * Sets the active calendar.
     * @param activeCalendar the calendar to set as active
     */
    public static void setActiveCalendar(Calendar activeCalendar) {
        ActiveCalendar.activeCalendar = activeCalendar;
    }
    /**
     * Returns the currently active calendar if set.
     *
     * @return the single shared instance of an active {@link Calendar}
     * @throws FileNotOpenException if no active calendar is currently set
     */
    public static Calendar getActiveCalendar() throws FileNotOpenException{
        if(activeCalendar == null) throw new FileNotOpenException("ERROR: no active calendar");
        return activeCalendar;
    }

    /**
     * Checks whether an active calendar is currently set.
     *
     * @return {@code true} if an active calendar exists;
     *         {@code false} otherwise
     */
    public static boolean isSet(){
        return activeCalendar != null;
    }

}
