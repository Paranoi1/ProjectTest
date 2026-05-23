package bg.tu_varna.sit.f24621743.commandHandling.commands.baseCommands;

import bg.tu_varna.sit.f24621743.commandHandling.CLICommand;
import bg.tu_varna.sit.f24621743.commandHandling.commands.MainCommandMap;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;

/**
 * Command that displays information for all supported CLI commands.
 */
public class HelpCommand implements CLICommand {

    /**
     * Executes the help command.
     *
     * @return string representation of a list with all supported commands and their parameters.
     */
    @Override
    public String action() {
        MainCommandMap mainCommandMap = new MainCommandMap();
        StringBuilder sb = new StringBuilder();
        sb.append("The following commands are supported:\n");

        for (String key : mainCommandMap.getCommandmap().keySet()) {
            sb.append(mainCommandMap.getCommandmap().get(key)).append("\n");
        }
        return sb.toString();
    }
}
