package bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.FileOpening;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;

/**
 * Command responsible for opening a calendar file.

 */
public class OpenCommand implements CLICommand {

    private String fileLocation;

    /**
     *  Loads a calendar from a given file location,
     *  parses its content, and sets it as the {@link ActiveCalendar}.
     *
     * @return confirmation message.
     */
    @Override
    public String action() {

        FileOpening fo = new FileOpening();
        Calendar calendar = fo.openCalendar(fileLocation);
        ActiveCalendar.setActiveCalendar(calendar);

        return "The file has been opened";
    }

    public OpenCommand(String fileLocation) {
        this.fileLocation = fileLocation;
    }


}
