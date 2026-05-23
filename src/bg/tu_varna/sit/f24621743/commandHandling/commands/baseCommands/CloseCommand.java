package bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;

/**
 * Command that closes currently active calendar.
 * <p>
 *      It command clears all loaded events from the calendar and
 *      removes the active calendar reference from {@link ActiveCalendar}.
 * </p>
 */
public class CloseCommand implements CLICommand {
    /**
     * The calendar instance to be closed.
     */
    private Calendar calendar;

    /**
     * Constructs a new CloseCommand.
     *
     * @param calendar currently opened calendar.
     */
    public CloseCommand(Calendar calendar) {
        this.calendar = calendar;
    }

    /**
     * Executes the close operation.
     * <p>
     *      Clears all events from the calendar and unsets the active
     *      calendar reference.
     * </p>
     *
     * @return confirmation message.
     */

    @Override
    public String action() {
        calendar.clearCalendar();
        ActiveCalendar.setActiveCalendar(null);
        return "The file has been closed";
    }
}
