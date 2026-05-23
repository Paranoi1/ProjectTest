package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;

import java.time.LocalDate;


/**
 * This command marks all events on a given date as holidays.
 */
public class HolidayCommand implements CLICommand {
    /**
     * The date to be marked as a holiday.
     */
    private LocalDate date;
    /**
     * The currently active calendar
     */
    private Calendar calendar;

    /**
     * Constructs a new HolidayCommand.
     *
     * @param date the date to mark as a holiday.
     * @param calendar the calendar containing events.
     */
    public HolidayCommand(LocalDate date, Calendar calendar) {
        this.date = date;
        this.calendar = calendar;
    }

    /**
     * Executes the holiday operation.
     * <p>
     *      All events with the given date are updated
     *      to be holidays.
     * </p>
     *
     * @return confirmation message.
     */
    @Override
    public String action() {

        for (Event e : calendar.getEvents()){
            if(e.getDate().equals(date)){
                e.setHoliday(true);
            }
        }
        return "Holiday has been set";
    }
}
