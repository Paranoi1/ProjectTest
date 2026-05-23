package bg.tu_varna.sit.f24621743.commandHandling.commandFactories;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.CalendarManager;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.HolidayCommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.MergeCommand;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.FileOpening;

/**
 * Factory responsible for validation data and creating {@link MergeCommand} instances.
 */
public class MergeFactory implements CommandFactory{


    /**
     * Creates a {@link MergeCommand} using given parameters.
     *<p>
     *     Checks if a calendar with a given file location exists.
     *</p>
     * @param parameters arguments that are needed execute {@link MergeCommand}:
     *                   <ul>
     *                       <li>[0] location of the calendar to merge with </li>
     *                   </ul>
     *
     * @return {@link HolidayCommand} instance.
     *
     * @throws CommandParsingException if the parameter count is incorrect
     * or the date format is invalid.
     */
    @Override
    public CLICommand create(String[] parameters) throws CommandParsingException {
        FileOpening fo = new FileOpening();

        if(parameters.length != 1){
            throw new CommandParsingException("ERROR: Command merge requires 1 parameter");
        }

        try{
            Calendar activeCalendar = ActiveCalendar.getActiveCalendar();
            String fileLocation = parameters[0];

            if(!CalendarManager.doesExist(fileLocation)){
                throw new CommandParsingException("ERROR: Given calendar does not exist");
            }

            Calendar calendar =  fo.openCalendar(fileLocation);

            return new MergeCommand(activeCalendar, calendar);

        }catch (FileNotOpenException e){
            throw new CommandParsingException(e.getMessage());
        }

    }

    /**
     * Returns {@code String} representation of the command with its name and parameters,
     * used for the {@link HelpCommand}
     *
     * @return command usage description
     */
    @Override
    public String toString() {
        return  ">merge <calendar> - transfers all events from a give calendar to an active calendar";
    }
}
