package View;

import Controller.Controller;
import Model.Expression.ArithExp;
import Model.Expression.ValueExp;
import Model.Expression.VarExp;
import Model.PrgState.PrgState;
import Model.Statement.*;
import Model.Type.BoolType;
import Model.Type.IntType;
import Model.Value.BoolValue;
import Model.Value.IntValue;
import Repository.IRepository;

import java.io.IOException;
import java.util.Scanner;

public class View {
    Controller controller;
    boolean displayFlag=false;

    public View(Controller controller){
        this.controller=controller;
    }

    public View(IRepository repository){
        this.controller = new Controller(repository);
    }

    public void printMenu(){
        System.out.println("0. Exit");
        System.out.print("""
                1. Program 1:
                \t int v;
                \t print(v)
                """);
        System.out.print("""
                2. Program 2:
                \tint a,b;
                \ta=2+(5*3);
                \tb=a+1;
                \tprint(b);
                """);
        System.out.print("""
                3. Program 3:
                \tbool a;
                \tint v;
                \ta=true;
                \tif(a) then v=2
                \telse v=3;
                \tprint(v);
                """);
    }

    public void addProgram(PrgState prgState){
        controller.addProgram(prgState);
    }

    public void executeOption(int option) throws IOException {
        if(option==0) return;
        else if(option==1){
            IStatement ex1=new CompStatement(new VarDeclarationStatement("v", new IntType()), new CompStatement(new AssignStatement("v", new ValueExp(new IntValue(2))), new PrintStatement(new VarExp("v"))));
            PrgState program1 = new PrgState(ex1);
            controller.addProgram(program1);
            controller.allSteps();
        }
        else if(option==2){
            IStatement ex2 =new CompStatement(new VarDeclarationStatement("a", new IntType()),
                            new CompStatement(new VarDeclarationStatement("b", new IntType()),
                            new CompStatement(new AssignStatement("a", new ArithExp(1,new ValueExp(new IntValue(2)), new ArithExp(3, new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5))))),
                            new CompStatement(new AssignStatement("b", new ArithExp(1, new VarExp("a"), new ValueExp(new IntValue(1)))), new PrintStatement(new VarExp("b"))))));
            PrgState program2 = new PrgState(ex2);
            controller.addProgram(program2);
            controller.allSteps();
        }
        else if(option==3){
            IStatement ex3 =new CompStatement(new VarDeclarationStatement("a", new BoolType()),
                            new CompStatement(new VarDeclarationStatement("v", new IntType()),
                            new CompStatement(new AssignStatement("a", new ValueExp(new BoolValue(true))),
                            new CompStatement(new IfStatement(new VarExp("a"), new AssignStatement("v", new ValueExp(new IntValue(2))), new AssignStatement("v", new ValueExp(new IntValue(3)))),
                            new PrintStatement(new VarExp("v"))))));
            PrgState program3 = new PrgState(ex3);
            controller.addProgram(program3);
            controller.allSteps();
        }
        else System.out.println("Invalid Option");
    }

    public void start() throws IOException {
        int option;
        printMenu();;
        while(true){
            System.out.print(">>");
            Scanner sc = new Scanner(System.in);
            try{
                option=Integer.parseInt(sc.nextLine());
                if(option==0) break;
            } catch (NumberFormatException e){
                System.out.println("Invalid Option");
                executeOption(-1);
                continue;
            }
            executeOption(option);
        }
    }
}
