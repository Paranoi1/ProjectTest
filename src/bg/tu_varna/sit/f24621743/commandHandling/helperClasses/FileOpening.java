package bg.tu_varna.sit.f24621743.commandHandling.helperClasses;

import bg.tu_varna.sit.f24621743.calendar.ActiveCalendar;
import bg.tu_varna.sit.f24621743.calendar.Calendar;
import bg.tu_varna.sit.f24621743.calendar.CalendarManager;
import bg.tu_varna.sit.f24621743.calendar.EventParser;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


/**
 * Utility class that opens txt files
 * and parses their content into {@link Calendar} objects.
 */
public class FileOpening {

    /**
     * Opens a calendar in a given location and loads its events into a {@link Calendar} object.
     * If the file does not exist, it is automatically created.
     * <p>
     *     If the given calendar is already active, events are not loaded into it to avoid duplication.
     * </p>
     *
     * <p>
     *     If the given calendar already has some data in it, it gets cleared and data from a txt file overwrites it.
     * <p/>
     *
     * @param fileLocation the path to the txt file
     * @return {@link Calendar} that has been opened.
     */
    public Calendar openCalendar(String fileLocation){
        File file = createFile(fileLocation);

        try(FileReader fileReader = new FileReader(file)){
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            Calendar calendar = CalendarManager.getCalendar(file);

            if(!(ActiveCalendar.isSet() && calendar.equals(ActiveCalendar.getActiveCalendar()))){
                calendar.clearCalendar();
                String line;
                while((line = bufferedReader.readLine()) != null) {
                    calendar.addEvent(EventParser.parsEvent(line.split(" ")));
                }
            }


            bufferedReader.close();

            return calendar;

        }catch(IOException | ArrayIndexOutOfBoundsException e){
            System.out.println("Error: Wrong file path");
        }
        return null;
    }

    /**
     * Creates a file object for the given file path,
     * if the file does not exist, a new one is created.
     *
     * @param fileLocation the file path
     * @return the created or existing {@link File}.
     */
    public File createFile(String fileLocation){
        try {
            File myFile = new File(fileLocation);

            if (!myFile.exists()) {
                myFile.createNewFile();
            }
            return myFile;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
