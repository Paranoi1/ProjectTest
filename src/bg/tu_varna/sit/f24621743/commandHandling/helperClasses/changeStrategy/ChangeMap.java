package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.changeStrategy;

import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;

import java.util.HashMap;
import java.util.Map;

/**
 * Defines a map with option names tied their corresponding {@link ChangeEvent} instances.
 */
public class ChangeMap {

    /**
     * Internal mapping between option names and change strategies.
     */
    private Map<String,ChangeEvent> map = new HashMap<>();

    /**
     * Initializes the mapping of supported change operations.
     */
    public ChangeMap() {
        map.put("date", new ChangeDate());
        map.put("starttime", new ChangeStartTime());
        map.put("endtime", new ChangeEndTime());
        map.put("name", new ChangeName());
        map.put("note", new ChangeNote());
    }

    /**
     * Retrieves the corresponding {@link ChangeEvent} strategy for the given option.
     *
     * @param option name of the attribute to change.
     *
     * @return the corresponding change strategy implementation.
     *
     * @throws CommandParsingException if the option is not in the map.
     */
    public ChangeEvent get(String option) throws CommandParsingException{

        if (!map.containsKey(option)) {
            throw new CommandParsingException("ERROR: command 'change' doesn't support this option");
        }
        return map.get(option);
    }
}
