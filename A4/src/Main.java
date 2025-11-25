import Controller.Controller;
import Model.Expression.*;
import Model.MyException.MyException;
import Model.PrgState.PrgState;
import Model.Statement.*;
import Model.Type.BoolType;
import Model.Type.IntType;
import Model.Type.RefType;
import Model.Type.StringType;
import Model.Value.IntValue;
import Model.Value.StringValue;
import Repository.Repository;
import View.Command.ExitCommand;
import View.Command.RunExample;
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

        Repository repo6 = new Repository("logFile6.txt");
        Controller controller6 = new Controller(repo6);
        IStatement ex6=new CompStatement(new VarDeclarationStatement("v", new RefType(new IntType())),
                        new CompStatement(new HeapAllocationStatement("v", new ValueExp(new IntValue(20))),
                        new CompStatement(new VarDeclarationStatement("a", new RefType(new RefType(new IntType()))),
                        new CompStatement(new HeapAllocationStatement("a", new VarExp("v")),
                        new CompStatement(new PrintStatement(new VarExp("v")),
                        new PrintStatement(new VarExp("a")))))));
        PrgState program6 = new PrgState(ex6);
        controller6.addProgram(program6);

        Repository repo7 = new Repository("logFile7.txt");
        Controller controller7 = new Controller(repo7);
        IStatement ex7=new CompStatement(new VarDeclarationStatement("v", new RefType(new IntType())),
                        new CompStatement(new HeapAllocationStatement("v", new ValueExp(new IntValue(20))),
                        new CompStatement(new VarDeclarationStatement("a", new RefType(new RefType(new IntType()))),
                        new CompStatement(new HeapAllocationStatement("a", new VarExp("v")),
                        new CompStatement(new PrintStatement(new ReadHeapExp(new VarExp("v"))),
                        new PrintStatement(new ArithExp(1, new ReadHeapExp(new ReadHeapExp( new VarExp("a"))), new ValueExp(new IntValue(5)))))))));
        PrgState program7 = new PrgState(ex7);
        controller7.addProgram(program7);

        Repository repo8 = new Repository("logFile8.txt");
        Controller controller8 = new Controller(repo8);
        IStatement ex8=new CompStatement(new VarDeclarationStatement("v", new RefType(new IntType())),
                        new CompStatement(new HeapAllocationStatement("v", new ValueExp(new IntValue(20))),
                        new CompStatement(new PrintStatement(new ReadHeapExp(new VarExp("v"))),
                        new CompStatement(new WriteHeapStatement("v", new ValueExp(new IntValue(30))),
                        new PrintStatement(new ArithExp(1, new ReadHeapExp( new VarExp("v")), new ValueExp(new IntValue(5))))))));
        PrgState program8 = new PrgState(ex8);
        controller8.addProgram(program8);

        Repository repo9 = new Repository("logFile9.txt");
        Controller controller9 = new Controller(repo9);
        IStatement ex9 =new CompStatement(new VarDeclarationStatement("v", new IntType()),
                        new CompStatement(new AssignStatement("v", new ValueExp(new IntValue(4))),
                        new CompStatement(new WhileStatement(new RelationalExp(new VarExp("v"), new ValueExp(new IntValue(0)),">"),
                                                new CompStatement( new PrintStatement(new VarExp("v")),
                                                new AssignStatement("v", new ArithExp(2, new VarExp("v"), new ValueExp(new IntValue(1)))))),
                        new PrintStatement(new VarExp("v")))));
        PrgState program9 = new PrgState(ex9);
        controller9.addProgram(program9);

        Repository repo10 = new Repository("logFile10.txt");
        Controller controller10 = new Controller(repo10);
        IStatement ex10=new CompStatement(new VarDeclarationStatement("v", new RefType(new IntType())),
                        new CompStatement(new HeapAllocationStatement("v", new ValueExp(new IntValue(20))),
                        new CompStatement(new VarDeclarationStatement("a", new RefType(new RefType(new IntType()))),
                        new CompStatement(new HeapAllocationStatement("a", new VarExp("v")),
                        new CompStatement(new HeapAllocationStatement("v", new ValueExp(new IntValue(30))),
                        new PrintStatement(new ReadHeapExp(new ReadHeapExp( new VarExp("a")))))))));

        PrgState program10 = new PrgState(ex10);
        controller10.addProgram(program10);

        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0","Exit\n"));
        menu.addCommand(new RunExample("1","Program 1:\n"+ex1.toString()+"\n",controller1));
        menu.addCommand(new RunExample("2","Program 2:\n"+ex2.toString()+"\n",controller2));
        menu.addCommand(new RunExample("3", "Program 3:\n"+ex3.toString()+"\n",controller3));
        menu.addCommand(new RunExample("4", "Program 4:\n"+ex4.toString()+"\n",controller4));
        menu.addCommand(new RunExample("5","Program 5:\n"+ex5.toString()+"\n",controller5));
        menu.addCommand(new RunExample("6","Program 6:\n"+ex6.toString()+"\n",controller6));
        menu.addCommand(new RunExample("7","Program 7:\n"+ex7.toString()+"\n",controller7));
        menu.addCommand(new RunExample("8","Program 8:\n"+ex8.toString()+"\n",controller8));
        menu.addCommand(new RunExample("9","Program 9:\n"+ex9.toString()+"\n",controller9));
        menu.addCommand(new RunExample("10","Program 10:\n"+ex10.toString()+"\n",controller10));
        menu.show();
    }
}
