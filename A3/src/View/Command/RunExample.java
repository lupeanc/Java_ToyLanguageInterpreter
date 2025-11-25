package View.Command;

import Controller.Controller;
import Model.MyException.MyException;

import java.io.IOException;
import java.util.List;

public class RunExample extends Command{
    private Controller controller;

    public RunExample(String key, String description, Controller controller){
        super(key, description);
        this.controller = controller;
    }
    @Override
    public void execute(){
        try{
            controller.allSteps();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public Controller getController(){
        return this.controller;
    }

    public String toString(){
        return this.getKey() + " " + this.getDescription();
    }
}