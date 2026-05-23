package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.mergeMenuHandling;

import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commandFactories.CommandFactory;

/**
 * Factory responsible for creating a command that modifies the second event involved in a merge conflict.
 *
 * <p>
 *      This factory is part of the merge submenu interactions and uses
 *      {@link MergeSubMenu} static variables to retrieve the second conflicting event.
 * </p>
 *
 * <p>
 *      It delegates validation and command creation to
 *      {@link NewValuesValidator}.
 * </p>
 */
public class ChangeSecondEventFactory implements CommandFactory {

    /**
     * Creates a command for modifying the second conflicting event.
     *
     * <p>
     *      The event is retrieved from {@link MergeSubMenu#e2}.
     *      Parameters are validated and then converted into {@link ChangeValuesCommand}
     *      using {@link NewValuesValidator}
     * </p>
     *
     * @param parameters new values for the event.
     * @return command that applies changes to the event.
     *
     * @throws CommandParsingException if the parameters are invalid
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        NewValuesValidator newValuesValidator = new NewValuesValidator();
        Event e = MergeSubMenu.e2;

        return newValuesValidator.getChangeValuesCommand(e, parameters);
    }
}