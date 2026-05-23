package bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands;

import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.Event;
import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.FileNotOpenException;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;


/**
 * Command responsible for calculating and workload statistics throughout days of the week
 * within a specified date range.
 * <p>
 *      The command gets all the events between two dates,
 *      sums their durations based on the day of a week and sorts
 *      it by hours.
 * </p>
 */
public class BusyDaysCommand implements CLICommand {
    /**
     * Starting date.
     */
    private LocalDate dateFrom;
    /**
     * Ending date.
     */
    private LocalDate dateTo;
    /**
     * Calendar from which the events are taken,
     */
    private Calendar calendar;

    /**
     * Constructs a new BusyDaysCommand.
     *
     * @param dateFrom the start date of the search.
     * @param dateTo the end date of the search.
     * @param calendar the calendar containing events.
     */
    public BusyDaysCommand(LocalDate dateFrom, LocalDate dateTo, Calendar calendar) {
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
        this.calendar = calendar;
    }


    /**
     * Executes the command.
     * <p>
     * Retrieves all events between the given dates,
     * calculates the total busy hours for each day of
     * the week, and returns the result as a String.
     * </p>
     *
     * @return string formatted as a map {@link DayOfWeek} - {@code Double} busy hours,
     * sorted by value.
     *
     */
    @Override
    public String action() {
        List<Event> localEvents = calendar.getEventsBetweenDates(dateFrom, dateTo);
        Map<DayOfWeek, Double> week = new HashMap<>();

        week = initMap(week);
        for(Event e : localEvents){
            double value = 0;
            value = week.get(e.getDate().getDayOfWeek());
            value += e.getBusyTime();
            week.put(e.getDate().getDayOfWeek(), value);
        }

        return weekToString(week);
    }

    /**
     * Converts the map into a formatted string.
     * <p>
     * Days are sorted by total busy hours.
     * </p>
     *
     * @param map contains total busy hours for each day of a week.
     * @return string representation of the map.
     */
    private String weekToString(Map<DayOfWeek, Double> map){
        StringBuilder sb = new StringBuilder();

        List<Map.Entry<DayOfWeek, Double>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.<DayOfWeek, Double>comparingByValue().reversed());

        for (Map.Entry<DayOfWeek, Double> entry : list) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        return sb.toString();
    }

    /**
     * Initializes a map with all days of the week
     * set to {@code 0.0} hours.
     *
     * @param week the map to initialize
     * @return the initialized map
     */
    Map<DayOfWeek, Double> initMap(Map<DayOfWeek, Double> week){
        for(DayOfWeek dow : DayOfWeek.values()){
            week.put(dow, 0.0);
        }
        return week;
    }

}
