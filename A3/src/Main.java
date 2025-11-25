import Controller.Controller;
import Model.Expression.ArithExp;
import Model.Expression.RelationalExp;
import Model.Expression.ValueExp;
import Model.Expression.VarExp;
import Model.MyException.MyException;
import Model.PrgState.PrgState;
import Model.Statement.*;
import Model.Type.BoolType;
import Model.Type.IntType;
import Model.Type.StringType;
import Model.Value.IntValue;
import Model.Value.StringValue;
import Repository.Repository;
import View.Command.ExitCommand;
import View.Command.RunExample;
import View.View;
import View.TextMenu;

import java.io.IOException;

public class Main {
    public static void main() throws MyException, IOException {
        Repository repo1 = new Repository("logFile1.txt");
        Controller controller1 = new Controller(repo1);
        IStatement ex1=new CompStatement(new VarDeclarationStatement("v", new IntType()), new CompStatement(new AssignStatement("v", new ValueExp(new IntValue(2))), new PrintStatement(new VarExp("v"))));
        PrgState program1 = new PrgState(ex1);
        controller1.addProgram(program1);

        Repository repo2 = new Repository("logFile2.txt");
        Controller controller2 = new Controller(repo2);
        IStatement ex2= new CompStatement(new VarDeclarationStatement("a", new IntType()),
                        new CompStatement(new VarDeclarationStatement("b", new IntType()),
                        new CompStatement(new AssignStatement("a", new ArithExp(1,new ValueExp(new IntValue(2)), new ArithExp(3, new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5))))),
                        new CompStatement(new AssignStatement("b", new ArithExp(1, new VarExp("a"), new ValueExp(new IntValue(1)))), new PrintStatement(new VarExp("b"))))));
        PrgState program2 = new PrgState(ex2);
        controller2.addProgram(program2);

        Repository repo3 = new Repository("logFile3.txt");
        Controller controller3 = new Controller(repo3);
        IStatement ex3= new CompStatement(new VarDeclarationStatement("a", new IntType()),
                        new CompStatement(new VarDeclarationStatement("b", new IntType()),
                        new CompStatement(new AssignStatement("a", new ArithExp(1,new ValueExp(new IntValue(2)), new ArithExp(3, new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5))))),
                        new CompStatement(new AssignStatement("b", new ArithExp(1, new VarExp("a"), new ValueExp(new IntValue(1)))), new PrintStatement(new VarExp("b"))))));
        PrgState program3 = new PrgState(ex3);
        controller3.addProgram(program3);

        Repository repo4 = new Repository("logFile4.txt");
        Controller controller4 = new Controller(repo4);
        IStatement ex4= new CompStatement(new VarDeclarationStatement("v", new IntType()),
                        new CompStatement(new AssignStatement("v", new ValueExp(new IntValue(2))),
                        new CompStatement(new VarDeclarationStatement("w", new IntType()),
                        new CompStatement(new AssignStatement("w", new ValueExp(new IntValue(2))),
                        new CompStatement(new VarDeclarationStatement("isBiggerOrEqual", new BoolType()),
                        new CompStatement(new AssignStatement("isBiggerOrEqual", new RelationalExp(new VarExp("v"), new VarExp("w"), ">=")),
                        new PrintStatement(new VarExp("isBiggerOrEqual"))))))));
        PrgState program4 = new PrgState(ex4);
        controller4.addProgram(program4);

        Repository repo5 = new Repository("logFile5.txt");
        Controller controller5 = new Controller(repo5);
        IStatement ex5= new CompStatement(new VarDeclarationStatement("v", new StringType()),
                        new CompStatement(new AssignStatement("v", new ValueExp(new StringValue("test.txt"))),
                        new CompStatement(new OpenReadFile(new VarExp("v")),
                        new CompStatement(new VarDeclarationStatement("number", new IntType()),
                        new CompStatement(new ReadFileStatement(new VarExp("v"), "number"),
                        new CompStatement(new PrintStatement(new VarExp("number")),
                        new CompStatement(new ReadFileStatement(new VarExp("v"), "number"),
                        new CompStatement(new PrintStatement(new VarExp("number")),
                        new CloseReadFile(new VarExp("v"))))))))));
        PrgState program5 = new PrgState(ex5);
        controller5.addProgram(program5);

        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0","Exit\n"));
        menu.addCommand(new RunExample("1","Program 1:\n"+ex1.toString()+"\n",controller1));
        menu.addCommand(new RunExample("2","Program 2:\n"+ex2.toString()+"\n",controller2));
        menu.addCommand(new RunExample("3", "Program 3:\n"+ex3.toString()+"\n",controller3));
        menu.addCommand(new RunExample("4", "Program 4:\n"+ex4.toString()+"\n",controller4));
        menu.addCommand(new RunExample("5","Program 5:\n"+ex5.toString()+"\n",controller5));
        menu.show();
    }
}
