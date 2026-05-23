package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.SaveCommand;

import java.io.File;

/**
 * This factory handles the {@code save} command, save the content of {@link Calendar}
 * into the file that this calendar is tied to.
 * <p>
 * The save command does not require any parameters.
 */
public class SaveFactory implements CommandFactory{

    /**
     * Creates a command that saves the content of the {@link Calendar} into the txt file.
     *
     * @param parameters command parameters ignored for this command.
     * @return an {@link SaveCommand} instance.
     */
    @Override
    public CLICommand create(String[] parameters) {
        File file = ActiveCalendar.getActiveCalendar().getFile();
        return new SaveCommand(file);
    }

    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return ">save - saves all the changes into currently opened file";
    }
}
