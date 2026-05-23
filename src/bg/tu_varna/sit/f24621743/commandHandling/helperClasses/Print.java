package bg.tu_varna.sit.f24621743.commandHandling.helperClasses;

import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindSlotCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.FindSlotWithCommand;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class that has method for outputting String data to the console.
 */
public class Print {

    /**
     * Prints a single event to the console.
     *
     * @param e the event to print.
     */
    public static void printEvent(Event e){
        System.out.println(e.toString());
    }
    /**
     * Prints a list of events to the console.
     *
     * @param events the list of events to print.
     */
    public static String getEvents(List<Event> events){
        StringBuilder sb = new StringBuilder();
        for(Event e: events){
            sb.append(e.toString()).append("\n");
        }
        return sb.toString();
    }
    /**
     * Displays a message to the console.
     *
     * @param s the String to output.
     */
    public static void displayMessage(String s){
        System.out.println(s);
    }

    /**
     * Prints a set of dates to the console.
     * <p>
     * Used in {@link FindSlotCommand} and {@link FindSlotWithCommand} to display available dates.
     * Dates are formatted using the pattern that is specified in the static variable in the
     * {@link Event} class
     *
     * @param result the set of available slot dates.
     */
    public static String getAvailableSlots(Set<LocalDate> result){
        StringBuilder sb = new StringBuilder();
        for(LocalDate d: result){
            sb.append(d.format(DateTimeFormatter.ofPattern("dd/MM/yy"))).append("\n");
        }
        return sb.toString();
    }
}
