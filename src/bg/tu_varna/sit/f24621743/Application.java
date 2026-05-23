package bg.tu_varna.sit.f24621743;

import bg.tu_varna.sit.f24621743.commandHandling.*;
import bg.tu_varna.sit.f24621743.commandHandling.helperClasses.Print;
import bg.tu_varna.sit.f24621743.userInputHandling.ReadInputException;


//open C:\Temp\File.txt
public class Application {
    static void main(String[] args) {
        Menu mainMenu = new MainMenu();
        mainMenu.start(args);

        do {

            try{
                Print.displayMessage(mainMenu.handleInput());
            }
            catch(ReadInputException | CommandParsingException | CommandExecutionException | FileNotOpenException e){
                System.out.println(e.getMessage());
            }

        }while(true);
    }
}
