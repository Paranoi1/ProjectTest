package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.mergeMenuHandling;

import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.calendar.EventParser;
import bg.tu_varna.sit.f24621743.commandHandling.CommandHandler;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.Menu;
import bg.tu_varna.sit.f24621743.commandHandling.commands.MainCommandMap;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.MergeCommand;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;
import bg.tu_varna.sit.f24621743.userInputHandling.UserInput;

/**
 * Submenu used during to get user input to resolve conflicts during {@link MergeCommand}.
 * <p>
 *      This submenu allows the user to choose which conflicting event
 *      to modify. It temporarily replaces the main command map
 *      with merge-specific commands.
 * </p>
 */
public class MergeSubMenu implements Menu {
    /**
     * Global command handler used to execute user-selected actions.
     */
    private final CommandHandler cmd = CommandHandler.getInstance();

    /**
     * User input handler used to read interactive commands.
     */
    private final UserInput ui =  UserInput.getInstance();

    /**
     * Command map containing merge-specific commands.
     */
    private final MergeCommandMap map = new MergeCommandMap();

    /**
     * First event involved in the merge conflict.
     */
    protected static Event e1 = null;
    /**
     * Second event involved in the merge conflict.
     */
    protected static Event e2 = null;

    /**
     * Initializes the submenu with the conflicting events and
     * switches the command map to merge-specific commands.
     *
     * @param args array containing conflicting events.
     */
    @Override
    public void start(String[] args) {
        e1 = EventParser.parsEvent(args[0].split(" "));
        e2 = EventParser.parsEvent(args[1].split(" "));
        cmd.setCommandMap(map);
    }

    /**
     * Handles a single iteration of user interaction.
     * <p>
     *      Displays conflict resolution options, reads user input,
     *      and executes the selected merge command.
     * </p>
     *
     * @throws CommandParsingException if the user input is invalid.
     */
    @Override
    public String handleInput() throws CommandParsingException {
        displayChangeEventMessage(e1, e2);
        ui.readInput();
        return cmd.executeCommand(ui.getOperation(), ui.getParameters());
    }

    /**
     * Exits the submenu and restores the main application command map.
     */
    @Override
    public void exit() {
        cmd.setCommandMap(new MainCommandMap());
    }

    /**
     * Displays a message that shows what events are in conflict.
     *
     * @param event1 first conflicting event
     * @param event2 second conflicting event
     */
    private void displayChangeEventMessage(Event event1, Event event2) {
        Print.displayMessage("Chose an event that you want to move to another date:\n" +
                event1 + "\nor\n" +
                event2 + "\n"+
                "enter 1/2 <newDate> <newStartTime> <newEndTime> or enter any symbol to skip"
        );
    }
}
