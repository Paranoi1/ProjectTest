package bg.tu_varna.sit.f24621743.commandHandling.helperClasses.mergeMenuHandling;

import bg.tu_varna.sit.f24621743.commandHandling.CommandMap;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commandFactories.CommandFactory;
import bg.tu_varna.sit.f24621743.commandHandling.commands.calendarCommands.MergeCommand;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Implementation of a {@link CommandMap} that stores the factories used by the {@link MergeCommand}.
 * <p>
 *      This class is responsible for mapping string command names
 *      to their corresponding {@link CommandFactory} implementations.
 * </p>
 */
public class MergeCommandMap implements CommandMap {

    /**
     * Mapping of command names to their factories.
     */
    private final Map<String, CommandFactory> commandmap = new HashMap<>();

    /**
     * Initializes the command map.
     * <p>
     *      Each command string is associated with its corresponding factory
     *      responsible for creating executable commands.
     * </p
     */
    public MergeCommandMap() {
        commandmap.put("1", new ChangeFirstEventFactory());
        commandmap.put("2", new ChangeSecondEventFactory());
    }

    /**
     * Returns the {@link CommandFactory} associated with the given command name.
     *
     * @param commandName the name of the command to get.
     * @return the corresponding {@link CommandFactory}.
     *
     * @throws CommandParsingException if the command name does not exist in the map.
     */
    @Override
    public CommandFactory getCommand(String commandName) throws CommandParsingException {
        if (!commandmap.containsKey(commandName)) {
            throw new CommandParsingException("ERROR: input 1 or 2");
        }
        return commandmap.get(commandName);
    }

    /**
     * Returns a copy of the command map.
     *
     * @return a new {@link HashMap} containing all registered commands
     */
    @Override
    public Map<String, CommandFactory> getCommandmap() {
        return new HashMap<>(commandmap);
    }
}
