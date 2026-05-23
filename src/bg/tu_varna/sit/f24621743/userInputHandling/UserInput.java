package bg.tu_varna.sit.f24621743.userInputHandling;

import java.util.Scanner;

/**
 * Singleton class responsible for reading and parsing user input.
 * <p>
 * This class wraps a {@link Scanner} and converts input lines into {@code String[]}.
 * It has utility methods for getting the exact operation and parameters for it.
 */
public class UserInput {
    /**
     * Parsed user command split into tokens.
     */
    private String[] command;

    /**
     * Scanner used to read input from System.in.
     */
    private final Scanner scanner;
    /**
     * Singleton instance of UserInput.
     */
    private static UserInput instance;

    /**
     * Returns the singleton instance of {@code UserInput}.
     *
     * @return the single shared instance
     */
    public static UserInput getInstance(){
        if(instance == null){
            instance = new UserInput();
        }
        return instance;
    }

    /**
     * Initializes the input scanner.
     */
    private UserInput() {
        scanner = new Scanner(System.in);
    }

    /**
     * Reads a line of input from the user and parses it into command tokens.
     * <p>
     * The input is split by spaces into a {@code String[]} array.
     *
     * @throws ReadInputException if the input is empty.
     */
    public void readInput() throws ReadInputException{
        String prompt = scanner.nextLine();

        if (prompt.trim().isEmpty()) {
            throw new ReadInputException("ERROR: User input is empty");
        }
        command = prompt.split(" ");

    }

    /**
     * Returns the full parsed command as a String array.
     *
     * @return array containing operation and parameters
     */
    public String[] getCommand() {
        return command;
    }

    /**
     * Returns the operation name first element of the command String array.
     *
     * @return the command name in lowercase
     */
    public String getOperation() {
        return command[0].toLowerCase();
    }

    /**
     * Returns the parameters of the command.
     *
     * @return array of command parameters
     */
    public String[] getParameters() {
        String[] params = new String[command.length - 1];
        for (int i = 0; i < command.length-1; i++) {
            params[i] = command[i + 1].trim();
        }
        return params;
    }


    /**
     * Closes the input scanner.
     * <p>
     * called when the application shuts down.
     */
    public void closeScanner(){
        scanner.close();
    }
}
