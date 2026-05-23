package bg.tu_varna.sit.f24621743.commandHandling.commands;

import bg.tu_varna.sit.f24621743.commandHandling.CommandMap;
import bg.tu_varna.sit.f24621743.commandHandling.CommandParsingException;
import bg.tu_varna.sit.f24621743.commandHandling.commandFactories.*;
import bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands.HelpCommand;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Implementation of a {@link CommandMap} that stores and provides
 * access to the main command factories in the application.
 * <p>
 *      This class is responsible for mapping string command names
 *      to their corresponding {@link CommandFactory} implementations.
 *      It uses a {@link LinkedHashMap} to preserve insertion order, which is used for {@link HelpCommand}.
 * </p>
 */
public class MainCommandMap implements CommandMap {
    /**
     * Mapping of command names to their factories.
     */
    private final Map<String, CommandFactory> commandmap;

    /**
     * Initializes the command map.
     * <p>
     * Each command string is associated with its corresponding factory
     * responsible for creating executable commands.
     */
    public MainCommandMap() {
        commandmap = new LinkedHashMap<>();

        commandmap.put("open", new OpenFactory());
        commandmap.put("close", new CloseFactory());
        commandmap.put("save", new SaveFactory());
        commandmap.put("saveas", new SaveAsFactory());
        commandmap.put("help", new HelpFactory());
        commandmap.put("exit", new ExitFactory());

        commandmap.put("book", new BookFactory());
        commandmap.put("unbook", new UnbookFactory());
        commandmap.put("agenda", new AgendaFactory());
        commandmap.put("holiday", new HolidayFactory());
        commandmap.put("find", new FindFactory());
        commandmap.put("change", new ChangeFactory());
        commandmap.put("busydays", new BusyDaysFactory());
        commandmap.put("findslot", new FindSlotFactory());
        commandmap.put("findslotwith", new FindSlotWithFactory());
        commandmap.put("merge", new MergeFactory());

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
            throw new CommandParsingException("ERROR: No such command");
        }
        return commandmap.get(commandName);
    }

    /**
     * Returns a copy of the command map.
     *
     * @return a new {@link LinkedHashMap} containing all registered commands
     */
    @Override
    public Map<String, CommandFactory> getCommandmap() {
        return new LinkedHashMap<>(commandmap);
    }
}
