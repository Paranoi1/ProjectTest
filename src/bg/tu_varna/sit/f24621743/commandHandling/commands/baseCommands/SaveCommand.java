package bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;

import java.io.*;

/**
 * Command that saves the currently active calendar to a file.
 */
public class SaveCommand implements CLICommand {

    /**
     * The file where the calendar will be saved.
     */
    private File file;

    /**
     * Constructs a new SaveCommand.
     *
     * @param file the file to save the calendar into
     */
    public SaveCommand(File file) {
        this.file = file;
    }

    /**
     * Executes the save operation.
     * <p>
     *      Writes the string representation of the active
     *      calendar into the given file using {@link PrintWriter}.
     * </p>
     *
     * @return confirmation message.
     */
    @Override
    public String action() {

        try(PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.print(ActiveCalendar.getActiveCalendar().toString());
        }
        catch (IOException | NullPointerException e){
            System.out.println("ERROR: No file to save to");
        }

        return "The file has been saved";
    }
}
