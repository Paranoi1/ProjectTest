package bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.userInputHandling.UserInput;

/**
 * Command responsible for exiting the application.
 * <p>
 *      This command closes the user input scanner and
 *      shutdowns JVM
 * </p>
 */
public class ExitCommand implements CLICommand {

    /**
     * Executes the exit operation.
     * <p>
     *      Closes the {@link UserInput} scanner and closes
     *      the program.
     * </p>
     *
     * @return confirmation message.
     */
    @Override
    public String action() {
        UserInput.getInstance().closeScanner();
        System.exit(0);

        return "";
    }
}
