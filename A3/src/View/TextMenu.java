package View;
import Model.ADT.Dictionary.IMyDictionary;
import Model.ADT.Dictionary.MyDictionary;
import View.Command.Command;

import java.util.Dictionary;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TextMenu {

    private IMyDictionary<String, Command> commands;

    public TextMenu(){
        this.commands = new MyDictionary<String, Command>();
    }

    public void addCommand(Command c){
        this.commands.insert(c.getKey(), c);
    }

    private void printMenu(){
        for(Command c: commands.getAllValues()){
            String line = String.format("%s.%s", c.getKey(), c.getDescription());
            System.out.println(line);
        }
    }

    public void show(){

        Scanner scanner = new Scanner(System.in);
        boolean finished = false;
        while(!finished){
            System.out.println("============");
            System.out.println("MAIN MENU");
            System.out.println("============");
            printMenu();
            System.out.println("\nInput the option: ");
            String option = scanner.nextLine();
            Command c = commands.getValue(option);
            if(c == null){
                System.out.println("Invalid Option");
            }
            else {
                if(option == "0") {
                    finished = true;
                }
                c.execute();
            }
        }
        scanner.close();
    }
}