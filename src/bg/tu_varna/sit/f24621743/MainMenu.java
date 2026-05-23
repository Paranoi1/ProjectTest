package bg.tu_varna.sit.f24621743;

import bg.tu_varna.sit.f24621743.commandHandling.CommandHandler;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.Menu;
import bg.tu_varna.sit.f24621743.commandHandling.commands.MainCommandMap;
import bg.tu_varna.sit.f24621743.userInputHandling.UserInput;

/**
 * Main application menu responsible for handling user input
 * and executing commands from the {@link MainCommandMap}.
 * <p>
 *      This menu initializes the main command map and delegates
 *      user input processing to {@link CommandHandler}.
 * </p>
 */
public class MainMenu implements Menu {
    /**
     * Singleton instance used to read user input from the console.
     */
    UserInput ui = UserInput.getInstance();
    /**
     * Singleton command handler responsible for executing commands.
     */
    CommandHandler cmd = CommandHandler.getInstance();


    /**
     * Initializes the main menu and sets the default command map.
     *
     * @param args optional startup arguments.
     */
    @Override
    public void start(String[] args) {
        cmd.setCommandMap(new MainCommandMap());
    }


    /**
     * Reads user input and executes the corresponding command.
     *
     * @return the message that the command outputs after the execution.
     *
     * @throws CommandParsingException if the user input cannot be parsed into a valid command.
     */
    @Override
    public String handleInput() throws CommandParsingException {
        ui.readInput();
        return cmd.executeCommand(ui.getOperation(), ui.getParameters());
    }

    /**
     * Exits the main menu.
     */
    @Override
    public void exit() {
    }
}
