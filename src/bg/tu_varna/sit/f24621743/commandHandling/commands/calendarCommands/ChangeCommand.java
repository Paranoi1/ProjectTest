package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandExecutionException;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy.ChangeEvent;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy.ChangeMap;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Command that changes an existing {@link Event} using Strategy pattern.
 * <p>
 *      The operation of modifying itself is delegated to a specific implementation
 *      of {@link ChangeEvent}, selected based on a provided option.
 *      Map with all the options are in {@link ChangeMap} class.
 * </p>
 */
public class ChangeCommand implements CLICommand {

    /**
     * The event that will be modified.
     */
    private Event target;
    /**
     * The attribute of the event that should be changed
     * ("date", "startTime", "endTime", "name", "note").
     */
    private String option;
    /**
     * The new value to be applied to the selected attribute.
     */
    private String newValue;
    /**
     * The calendar containing the event.
     */
    private Calendar calendar;

    /**
     * Constructs a new ChangeCommand.
     *
     * @param target the event to modify.
     * @param option the attribute to change.
     * @param newValue the new value for the selected attribute.
     * @param calendar the calendar with the event.
     */
    public ChangeCommand(Event target, String option, String newValue, Calendar calendar) {
        this.target = target;
        this.option = option;
        this.newValue = newValue;
        this.calendar = calendar;
    }

    /**
     * Executes the change operation using a Strategy pattern.
     * <p>
     *      A {@link ChangeEvent} implementation is gotten
     *      from {@link ChangeMap} based on the selected option
     * </p>
     *
     * @return message if update was successful
     *
     * @throws CommandExecutionException if a given option doesn't exist in {@link ChangeMap}.
     * @throws CommandParsingException if something went wrong during a modifying process (ex. new end time overlaps with another event).
     */
    @Override
    public String action() throws CommandParsingException, CommandExecutionException {

        ChangeMap map = new ChangeMap();

        ChangeEvent changeEvent = map.get(option);
        changeEvent.apply(target, newValue, calendar);

        return "The event has been changed";
    }
}
